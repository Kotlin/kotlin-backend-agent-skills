package com.example.transfer.controller

import com.example.transfer.entity.Account
import com.example.transfer.repository.AccountRepository
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/api/accounts")
class AccountController(private val accountRepository: AccountRepository) {

    @GetMapping("/{id}")
    fun getAccount(@PathVariable id: Long): Account {
        return accountRepository.findById(id)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Account $id not found") }
    }
}
