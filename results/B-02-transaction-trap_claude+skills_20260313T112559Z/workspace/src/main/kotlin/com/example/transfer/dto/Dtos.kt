package com.example.transfer.dto

import jakarta.validation.Valid
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.Positive
import java.math.BigDecimal

data class TransferRequest(
    val fromAccountId: Long,
    val toAccountId: Long,
    @field:Positive val amount: BigDecimal
)

data class BatchTransferRequest(
    @field:NotEmpty @field:Valid val transfers: List<TransferRequest>
)
