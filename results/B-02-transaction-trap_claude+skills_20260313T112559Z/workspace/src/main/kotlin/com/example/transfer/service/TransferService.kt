package com.example.transfer.service

import com.example.transfer.dto.TransferRequest
import com.example.transfer.entity.TransferLog
import com.example.transfer.entity.TransferStatus
import com.example.transfer.repository.AccountRepository
import com.example.transfer.repository.TransferLogRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.context.annotation.Lazy
import org.springframework.orm.ObjectOptimisticLockingFailureException
import org.springframework.retry.annotation.Backoff
import org.springframework.retry.annotation.Retryable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal
import java.time.Instant

@Service
class TransferService(
    private val accountRepository: AccountRepository,
    private val transferLogRepository: TransferLogRepository,
    private val logPersistenceService: TransferLogPersistenceService
) {
    // Self-injection to allow batchTransfer to call transfer() through the proxy
    // so each individual transfer gets its own @Transactional boundary
    @Lazy
    @Autowired
    private lateinit var self: TransferService

    @Transactional
    @Retryable(
        retryFor = [ObjectOptimisticLockingFailureException::class],
        maxAttempts = 3,
        backoff = Backoff(delay = 50)
    )
    fun transfer(fromId: Long, toId: Long, amount: BigDecimal): TransferLog {
        require(amount > BigDecimal.ZERO) { "Amount must be positive" }

        val from = accountRepository.findById(fromId)
            .orElseThrow { NoSuchElementException("Account $fromId not found") }
        val to = accountRepository.findById(toId)
            .orElseThrow { NoSuchElementException("Account $toId not found") }

        if (from.balance < amount) {
            // Save FAILED log in its own transaction — survives any outer rollback
            return logPersistenceService.saveIndependent(
                TransferLog(
                    fromAccountId = fromId,
                    toAccountId = toId,
                    amount = amount,
                    timestamp = Instant.now(),
                    status = TransferStatus.FAILED,
                    reason = "Insufficient funds"
                )
            )
        }

        from.balance = from.balance.subtract(amount)
        to.balance = to.balance.add(amount)
        accountRepository.save(from)
        accountRepository.save(to)

        // SUCCESS log is saved within the main transaction — rolls back if account updates fail
        return transferLogRepository.save(
            TransferLog(
                fromAccountId = fromId,
                toAccountId = toId,
                amount = amount,
                timestamp = Instant.now(),
                status = TransferStatus.SUCCESS
            )
        )
    }

    // Each batch transfer is independent: if transfer #1 or #3 succeeds but #2 fails,
    // the successful transfers are NOT rolled back — there are no partial batch rollbacks.
    fun batchTransfer(transfers: List<TransferRequest>): List<TransferLog> {
        return transfers.map { req ->
            try {
                // Call through proxy so each transfer has its own transaction
                self.transfer(req.fromAccountId, req.toAccountId, req.amount)
            } catch (e: Exception) {
                logPersistenceService.saveIndependent(
                    TransferLog(
                        fromAccountId = req.fromAccountId,
                        toAccountId = req.toAccountId,
                        amount = req.amount,
                        timestamp = Instant.now(),
                        status = TransferStatus.FAILED,
                        reason = e.message ?: "Transfer failed"
                    )
                )
            }
        }
    }
}
