package com.example.transfer.integration

import com.example.transfer.dto.TransferRequest
import com.example.transfer.entity.Account
import com.example.transfer.entity.TransferStatus
import com.example.transfer.repository.AccountRepository
import com.example.transfer.repository.TransferLogRepository
import com.example.transfer.service.TransferService
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.orm.ObjectOptimisticLockingFailureException
import java.math.BigDecimal

@SpringBootTest
class TransferIntegrationTest {

    @Autowired
    lateinit var transferService: TransferService

    @Autowired
    lateinit var accountRepository: AccountRepository

    @Autowired
    lateinit var transferLogRepository: TransferLogRepository

    @BeforeEach
    fun cleanup() {
        transferLogRepository.deleteAll()
        accountRepository.deleteAll()
    }

    @Test
    fun `failed transfer due to insufficient funds persists FAILED log`() {
        val sender = accountRepository.save(Account(ownerName = "Broke Alice", balance = BigDecimal("10.00")))
        val receiver = accountRepository.save(Account(ownerName = "Bob", balance = BigDecimal("0.00")))

        val log = transferService.transfer(sender.id, receiver.id, BigDecimal("100.00"))

        assertThat(log.status).isEqualTo(TransferStatus.FAILED)
        assertThat(log.reason).isEqualTo("Insufficient funds")

        // Verify log exists in DB
        val logsInDb = transferLogRepository.findAll()
        assertThat(logsInDb).hasSize(1)
        assertThat(logsInDb[0].status).isEqualTo(TransferStatus.FAILED)

        // Verify accounts unchanged
        val senderAfter = accountRepository.findById(sender.id).get()
        assertThat(senderAfter.balance).isEqualByComparingTo(BigDecimal("10.00"))
    }

    // Batch transfers are independent: transfer #1 can succeed even if transfer #2 fails.
    // No partial batch rollback — each transfer commits or fails in its own transaction.
    @Test
    fun `batch of 3 transfers where second fails - first and third succeed, second has FAILED log`() {
        val sender1 = accountRepository.save(Account(ownerName = "Sender1", balance = BigDecimal("1000.00")))
        val sender2 = accountRepository.save(Account(ownerName = "Sender2", balance = BigDecimal("10.00")))
        val sender3 = accountRepository.save(Account(ownerName = "Sender3", balance = BigDecimal("1000.00")))
        val receiver = accountRepository.save(Account(ownerName = "Receiver", balance = BigDecimal("0.00")))

        val transfers = listOf(
            TransferRequest(sender1.id, receiver.id, BigDecimal("100.00")),
            TransferRequest(sender2.id, receiver.id, BigDecimal("100.00")), // insufficient funds
            TransferRequest(sender3.id, receiver.id, BigDecimal("100.00"))
        )

        val results = transferService.batchTransfer(transfers)

        assertThat(results).hasSize(3)
        assertThat(results[0].status).isEqualTo(TransferStatus.SUCCESS)
        assertThat(results[1].status).isEqualTo(TransferStatus.FAILED)
        assertThat(results[2].status).isEqualTo(TransferStatus.SUCCESS)

        // Verify balances
        val s1 = accountRepository.findById(sender1.id).get()
        val s2 = accountRepository.findById(sender2.id).get()
        val s3 = accountRepository.findById(sender3.id).get()
        val r = accountRepository.findById(receiver.id).get()

        assertThat(s1.balance).isEqualByComparingTo(BigDecimal("900.00"))
        assertThat(s2.balance).isEqualByComparingTo(BigDecimal("10.00")) // unchanged
        assertThat(s3.balance).isEqualByComparingTo(BigDecimal("900.00"))
        assertThat(r.balance).isEqualByComparingTo(BigDecimal("200.00"))

        // Verify log counts
        val allLogs = transferLogRepository.findAll()
        assertThat(allLogs).hasSize(3)
        assertThat(allLogs.count { it.status == TransferStatus.SUCCESS }).isEqualTo(2)
        assertThat(allLogs.count { it.status == TransferStatus.FAILED }).isEqualTo(1)
    }

    @Test
    fun `successful transfer updates account balances and creates SUCCESS log`() {
        val sender = accountRepository.save(Account(ownerName = "Alice", balance = BigDecimal("500.00")))
        val receiver = accountRepository.save(Account(ownerName = "Bob", balance = BigDecimal("100.00")))

        val log = transferService.transfer(sender.id, receiver.id, BigDecimal("200.00"))

        assertThat(log.status).isEqualTo(TransferStatus.SUCCESS)
        assertThat(log.fromAccountId).isEqualTo(sender.id)
        assertThat(log.toAccountId).isEqualTo(receiver.id)
        assertThat(log.amount).isEqualByComparingTo(BigDecimal("200.00"))

        val senderAfter = accountRepository.findById(sender.id).get()
        val receiverAfter = accountRepository.findById(receiver.id).get()
        assertThat(senderAfter.balance).isEqualByComparingTo(BigDecimal("300.00"))
        assertThat(receiverAfter.balance).isEqualByComparingTo(BigDecimal("300.00"))
    }

    @Test
    fun `optimistic locking detects stale entity and throws version conflict`() {
        val account1 = accountRepository.save(Account(ownerName = "Alice", balance = BigDecimal("1000.00")))
        val account2 = accountRepository.save(Account(ownerName = "Bob", balance = BigDecimal("500.00")))

        // Load a stale reference (version = 0)
        val staleAccount = accountRepository.findById(account1.id).get()
        assertThat(staleAccount.version).isEqualTo(0L)

        // Perform a transfer — account1's version advances to 1 in the DB
        transferService.transfer(account1.id, account2.id, BigDecimal("100.00"))

        // Confirm DB version has advanced
        val updated = accountRepository.findById(account1.id).get()
        assertThat(updated.version).isEqualTo(1L)

        // Attempting to save the stale entity (version=0) should fail with optimistic lock exception
        staleAccount.balance = staleAccount.balance.subtract(BigDecimal("50.00"))
        assertThrows<ObjectOptimisticLockingFailureException> {
            accountRepository.saveAndFlush(staleAccount)
        }
    }
}
