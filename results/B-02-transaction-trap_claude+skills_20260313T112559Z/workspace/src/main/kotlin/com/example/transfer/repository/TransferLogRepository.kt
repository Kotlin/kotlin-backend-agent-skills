package com.example.transfer.repository

import com.example.transfer.entity.TransferLog
import com.example.transfer.entity.TransferStatus
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TransferLogRepository : JpaRepository<TransferLog, Long> {
    fun findByFromAccountIdAndStatus(fromAccountId: Long, status: TransferStatus): List<TransferLog>
    fun findByStatus(status: TransferStatus): List<TransferLog>
}
