package com.example.transfer.service

import com.example.transfer.entity.Account
import com.example.transfer.entity.TransferLog
import com.example.transfer.entity.TransferStatus
import com.example.transfer.repository.AccountRepository
import com.example.transfer.repository.TransferLogRepository
import io.mockk.every
import io.mockk.mockk
import io.mockk.slot
import io.mockk.verify
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.math.BigDecimal
import java.time.Instant
import java.util.Optional

class TransferServiceUnitTest {

    private val accountRepository = mockk<AccountRepository>()
    private val transferLogRepository = mockk<TransferLogRepository>()
    private val logPersistenceService = mockk<TransferLogPersistenceService>()

    private val service = TransferService(accountRepository, transferLogRepository, logPersistenceService)

    @Test
    fun `successful transfer deducts from source, adds to destination, returns SUCCESS log`() {
        val from = Account(ownerName = "Alice", balance = BigDecimal("1000.00"))
        val to = Account(ownerName = "Bob", balance = BigDecimal("500.00"))
        val amount = BigDecimal("200.00")

        every { accountRepository.findById(1L) } returns Optional.of(from)
        every { accountRepository.findById(2L) } returns Optional.of(to)
        every { accountRepository.save(any()) } answers { firstArg() }

        val logSlot = slot<TransferLog>()
        every { transferLogRepository.save(capture(logSlot)) } answers { firstArg() }

        val result = service.transfer(1L, 2L, amount)

        assertThat(result.status).isEqualTo(TransferStatus.SUCCESS)
        assertThat(from.balance).isEqualByComparingTo(BigDecimal("800.00"))
        assertThat(to.balance).isEqualByComparingTo(BigDecimal("700.00"))
        assertThat(logSlot.captured.fromAccountId).isEqualTo(1L)
        assertThat(logSlot.captured.toAccountId).isEqualTo(2L)
        assertThat(logSlot.captured.amount).isEqualByComparingTo(amount)
        assertThat(logSlot.captured.status).isEqualTo(TransferStatus.SUCCESS)
        assertThat(logSlot.captured.reason).isNull()
        verify(exactly = 1) { accountRepository.save(from) }
        verify(exactly = 1) { accountRepository.save(to) }
    }

    @Test
    fun `insufficient funds returns FAILED log without modifying accounts`() {
        val from = Account(ownerName = "Alice", balance = BigDecimal("50.00"))
        val to = Account(ownerName = "Bob", balance = BigDecimal("500.00"))
        val amount = BigDecimal("100.00")

        every { accountRepository.findById(1L) } returns Optional.of(from)
        every { accountRepository.findById(2L) } returns Optional.of(to)

        val logSlot = slot<TransferLog>()
        every { logPersistenceService.saveIndependent(capture(logSlot)) } answers { firstArg() }

        val result = service.transfer(1L, 2L, amount)

        assertThat(result.status).isEqualTo(TransferStatus.FAILED)
        assertThat(result.reason).isEqualTo("Insufficient funds")
        assertThat(from.balance).isEqualByComparingTo(BigDecimal("50.00"))
        assertThat(to.balance).isEqualByComparingTo(BigDecimal("500.00"))
        assertThat(logSlot.captured.status).isEqualTo(TransferStatus.FAILED)
        verify(exactly = 0) { accountRepository.save(any()) }
        verify(exactly = 0) { transferLogRepository.save(any()) }
    }

    @Test
    fun `transfer with zero amount throws IllegalArgumentException`() {
        assertThrows<IllegalArgumentException> {
            service.transfer(1L, 2L, BigDecimal.ZERO)
        }
    }

    @Test
    fun `transfer with negative amount throws IllegalArgumentException`() {
        assertThrows<IllegalArgumentException> {
            service.transfer(1L, 2L, BigDecimal("-10.00"))
        }
    }

    @Test
    fun `transfer with non-existent account throws NoSuchElementException`() {
        every { accountRepository.findById(999L) } returns Optional.empty()

        assertThrows<NoSuchElementException> {
            service.transfer(999L, 2L, BigDecimal("100.00"))
        }
    }
}
