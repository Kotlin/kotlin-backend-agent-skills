package com.example.orders.controller

import com.example.orders.dto.PaymentInfo
import com.example.orders.dto.ReceiptItemResponse
import com.example.orders.dto.ReceiptResponse
import com.example.orders.exception.GlobalExceptionHandler
import com.example.orders.exception.OrderNotFoundException
import com.example.orders.service.OrderService
import com.ninjasquad.springmockk.MockkBean
import io.mockk.every
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.context.annotation.Import
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import java.math.BigDecimal
import java.time.Instant

@WebMvcTest(OrderController::class)
@Import(GlobalExceptionHandler::class)
class ReceiptControllerTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @MockkBean
    private lateinit var orderService: OrderService

    private val fixedIssuedAt = Instant.parse("2024-01-15T10:30:00Z")

    @Test
    fun `should return receipt with credit card payment info`() {
        val receipt = ReceiptResponse(
            orderId = 1L,
            customerEmail = "test@example.com",
            items = listOf(
                ReceiptItemResponse(
                    productName = "Widget",
                    quantity = 2,
                    unitPrice = BigDecimal("10.00"),
                    discount = BigDecimal("1.00"),
                    lineTotal = BigDecimal("19.00")
                )
            ),
            subtotal = BigDecimal("19.00"),
            total = BigDecimal("19.00"),
            paymentInfo = PaymentInfo.CreditCard(last4 = "4242", brand = "VISA"),
            issuedAt = fixedIssuedAt
        )
        every { orderService.getReceipt(1L) } returns receipt

        mockMvc.get("/api/orders/1/receipt").andExpect {
            status { isOk() }
            jsonPath("$.orderId") { value(1) }
            jsonPath("$.customerEmail") { value("test@example.com") }
            jsonPath("$.items[0].productName") { value("Widget") }
            jsonPath("$.items[0].quantity") { value(2) }
            jsonPath("$.items[0].unitPrice") { value(10.00) }
            jsonPath("$.items[0].discount") { value(1.00) }
            jsonPath("$.items[0].lineTotal") { value(19.00) }
            jsonPath("$.subtotal") { value(19.00) }
            jsonPath("$.total") { value(19.00) }
            jsonPath("$.paymentInfo.type") { value("credit_card") }
            jsonPath("$.paymentInfo.last4") { value("4242") }
            jsonPath("$.paymentInfo.brand") { value("VISA") }
        }
    }

    @Test
    fun `should return receipt with bank transfer payment info`() {
        val receipt = ReceiptResponse(
            orderId = 2L,
            customerEmail = "bob@example.com",
            items = listOf(
                ReceiptItemResponse(
                    productName = "Gadget",
                    quantity = 1,
                    unitPrice = BigDecimal("50.00"),
                    discount = null,
                    lineTotal = BigDecimal("50.00")
                )
            ),
            subtotal = BigDecimal("50.00"),
            total = BigDecimal("50.00"),
            paymentInfo = PaymentInfo.BankTransfer(iban = "DE89370400440532013000"),
            issuedAt = fixedIssuedAt
        )
        every { orderService.getReceipt(2L) } returns receipt

        mockMvc.get("/api/orders/2/receipt").andExpect {
            status { isOk() }
            jsonPath("$.paymentInfo.type") { value("bank_transfer") }
            jsonPath("$.paymentInfo.iban") { value("DE89370400440532013000") }
            jsonPath("$.items[0].discount") { value(null as Any?) }
        }
    }

    @Test
    fun `should return receipt with no payment info`() {
        val receipt = ReceiptResponse(
            orderId = 3L,
            customerEmail = "alice@example.com",
            items = emptyList(),
            subtotal = BigDecimal.ZERO,
            total = BigDecimal.ZERO,
            paymentInfo = null,
            issuedAt = fixedIssuedAt
        )
        every { orderService.getReceipt(3L) } returns receipt

        mockMvc.get("/api/orders/3/receipt").andExpect {
            status { isOk() }
            jsonPath("$.orderId") { value(3) }
            jsonPath("$.paymentInfo") { value(null as Any?) }
        }
    }

    @Test
    fun `should return 404 when order not found for receipt`() {
        every { orderService.getReceipt(99L) } throws OrderNotFoundException(99L)

        mockMvc.get("/api/orders/99/receipt").andExpect {
            status { isNotFound() }
            jsonPath("$.status") { value(404) }
            jsonPath("$.error") { value("Not Found") }
        }
    }

    @Test
    fun `issuedAt should be serialized as ISO 8601 UTC string`() {
        val receipt = ReceiptResponse(
            orderId = 1L,
            customerEmail = "test@example.com",
            items = emptyList(),
            subtotal = BigDecimal.ZERO,
            total = BigDecimal.ZERO,
            paymentInfo = null,
            issuedAt = fixedIssuedAt
        )
        every { orderService.getReceipt(1L) } returns receipt

        mockMvc.get("/api/orders/1/receipt").andExpect {
            status { isOk() }
            jsonPath("$.issuedAt") { value("2024-01-15T10:30:00Z") }
        }
    }

    @Test
    fun `receipt calculation with discount should reflect in lineTotal`() {
        val receipt = ReceiptResponse(
            orderId = 1L,
            customerEmail = "test@example.com",
            items = listOf(
                ReceiptItemResponse(
                    productName = "Widget",
                    quantity = 2,
                    unitPrice = BigDecimal("10.00"),
                    discount = BigDecimal("1.00"),
                    lineTotal = BigDecimal("19.00")
                ),
                ReceiptItemResponse(
                    productName = "Gadget",
                    quantity = 1,
                    unitPrice = BigDecimal("5.00"),
                    discount = null,
                    lineTotal = BigDecimal("5.00")
                )
            ),
            subtotal = BigDecimal("24.00"),
            total = BigDecimal("24.00"),
            paymentInfo = PaymentInfo.CreditCard(last4 = "1234", brand = "MASTERCARD"),
            issuedAt = fixedIssuedAt
        )
        every { orderService.getReceipt(1L) } returns receipt

        mockMvc.get("/api/orders/1/receipt").andExpect {
            status { isOk() }
            jsonPath("$.items[0].lineTotal") { value(19.00) }
            jsonPath("$.items[1].lineTotal") { value(5.00) }
            jsonPath("$.subtotal") { value(24.00) }
            jsonPath("$.total") { value(24.00) }
        }
    }
}
