package com.example.transfer.controller

import com.example.transfer.dto.BatchTransferRequest
import com.example.transfer.dto.TransferRequest
import com.example.transfer.entity.TransferLog
import com.example.transfer.service.TransferService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/transfers")
class TransferController(private val transferService: TransferService) {

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    fun transfer(@Valid @RequestBody request: TransferRequest): TransferLog {
        return transferService.transfer(request.fromAccountId, request.toAccountId, request.amount)
    }

    @PostMapping("/batch")
    @ResponseStatus(HttpStatus.OK)
    fun batchTransfer(@Valid @RequestBody request: BatchTransferRequest): List<TransferLog> {
        return transferService.batchTransfer(request.transfers)
    }
}
