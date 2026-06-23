package com.example.transfer.service

import com.example.transfer.entity.TransferLog
import com.example.transfer.repository.TransferLogRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Propagation
import org.springframework.transaction.annotation.Transactional

/**
 * Saves transfer logs in an independent transaction (REQUIRES_NEW).
 * This ensures FAILED logs are persisted even if the calling transaction rolls back.
 */
@Service
class TransferLogPersistenceService(private val transferLogRepository: TransferLogRepository) {

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    fun saveIndependent(log: TransferLog): TransferLog = transferLogRepository.save(log)
}
