package com.example.orders.controller

import com.example.orders.domain.OrderStatus
import com.example.orders.domain.PaymentInfo
import com.example.orders.dto.OrderItemResponse
import com.example.orders.dto.OrderResponse
import com.example.orders.dto.ReceiptItemResponse
import com.example.orders.dto.ReceiptResponse
import com.example.orders.exception.GlobalExceptionHandler
import com.example.orders.exception.OrderCancellationException
import com.example.orders.exception.OrderNotFoundException
import com.example.orders.service.OrderService
import com.ninjasquad.springmockk.MockkBean
import io.mockk.every
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.context.annotation.Import
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.PageRequest
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.patch
import org.springframework.test.web.servlet.post
import java.math.BigDecimal
import java.time.Instant

@WebMvcTest(OrderController::class)
@Import(GlobalExceptionHandler::class)
class OrderControllerTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @MockkBean
    private lateinit var orderService: OrderService

    private fun buildOrderResponse(
        id: Long = 1L,
        status: OrderStatus = OrderStatus.CREATED
    ) = OrderResponse(
        id = id,
        customerEmail = "test@example.com",
        status = status,
        items = listOf(
            OrderItemResponse(id = 1L, productName = "Widget", quantity = 2, unitPrice = BigDecimal("10.00"))
        ),
        totalAmount = BigDecimal("20.00"),
        createdAt = Instant.parse("2024-01-01T00:00:00Z"),
        updatedAt = Instant.parse("2024-01-01T00:00:00Z")
    )

    @Test
    fun `should create order and return 201`() {
        every { orderService.createOrder(any()) } returns buildOrderResponse()

        mockMvc.post("/api/orders") {
            contentType = MediaType.APPLICATION_JSON
            content = """
                {
                    "customerEmail": "test@example.com",
                    "items": [
                        {"productName": "Widget", "quantity": 2, "unitPrice": 10.00}
                    ]
                }
            """.trimIndent()
        }.andExpect {
            status { isCreated() }
            jsonPath("$.id") { value(1) }
            jsonPath("$.customerEmail") { value("test@example.com") }
            jsonPath("$.status") { value("CREATED") }
            jsonPath("$.totalAmount") { value(20.00) }
            jsonPath("$.items[0].productName") { value("Widget") }
        }
    }

    @Test
    fun `should return 400 when creating order with invalid email`() {
        mockMvc.post("/api/orders") {
            contentType = MediaType.APPLICATION_JSON
            content = """
                {
                    "customerEmail": "not-an-email",
                    "items": [
                        {"productName": "Widget", "quantity": 1, "unitPrice": 10.00}
                    ]
                }
            """.trimIndent()
        }.andExpect {
            status { isBadRequest() }
            jsonPath("$.status") { value(400) }
            jsonPath("$.error") { value("Validation Error") }
        }
    }

    @Test
    fun `should return 400 when creating order with empty items`() {
        mockMvc.post("/api/orders") {
            contentType = MediaType.APPLICATION_JSON
            content = """
                {
                    "customerEmail": "test@example.com",
                    "items": []
                }
            """.trimIndent()
        }.andExpect {
            status { isBadRequest() }
            jsonPath("$.status") { value(400) }
        }
    }

    @Test
    fun `should return 400 when creating order with zero quantity`() {
        mockMvc.post("/api/orders") {
            contentType = MediaType.APPLICATION_JSON
            content = """
                {
                    "customerEmail": "test@example.com",
                    "items": [
                        {"productName": "Widget", "quantity": 0, "unitPrice": 10.00}
                    ]
                }
            """.trimIndent()
        }.andExpect {
            status { isBadRequest() }
            jsonPath("$.status") { value(400) }
        }
    }

    @Test
    fun `should return 400 when creating order with zero unit price`() {
        mockMvc.post("/api/orders") {
            contentType = MediaType.APPLICATION_JSON
            content = """
                {
                    "customerEmail": "test@example.com",
                    "items": [
                        {"productName": "Widget", "quantity": 1, "unitPrice": 0.00}
                    ]
                }
            """.trimIndent()
        }.andExpect {
            status { isBadRequest() }
            jsonPath("$.status") { value(400) }
        }
    }

    @Test
    fun `should return order when found by id`() {
        every { orderService.getOrder(1L) } returns buildOrderResponse()

        mockMvc.get("/api/orders/1").andExpect {
            status { isOk() }
            jsonPath("$.id") { value(1) }
            jsonPath("$.customerEmail") { value("test@example.com") }
        }
    }

    @Test
    fun `should return 404 when order not found`() {
        every { orderService.getOrder(99L) } throws OrderNotFoundException(99L)

        mockMvc.get("/api/orders/99").andExpect {
            status { isNotFound() }
            jsonPath("$.status") { value(404) }
            jsonPath("$.error") { value("Not Found") }
        }
    }

    @Test
    fun `should return paginated orders without status filter`() {
        val orders = listOf(buildOrderResponse(id = 1L), buildOrderResponse(id = 2L))
        val pageable = PageRequest.of(0, 20)
        every { orderService.listOrders(null, any()) } returns PageImpl(orders, pageable, 2L)

        mockMvc.get("/api/orders").andExpect {
            status { isOk() }
            jsonPath("$.content.length()") { value(2) }
            jsonPath("$.totalElements") { value(2) }
        }
    }

    @Test
    fun `should return paginated orders filtered by status`() {
        val orders = listOf(buildOrderResponse(status = OrderStatus.CONFIRMED))
        val pageable = PageRequest.of(0, 20)
        every { orderService.listOrders(OrderStatus.CONFIRMED, any()) } returns PageImpl(orders, pageable, 1L)

        mockMvc.get("/api/orders?status=CONFIRMED").andExpect {
            status { isOk() }
            jsonPath("$.content[0].status") { value("CONFIRMED") }
        }
    }

    @Test
    fun `should cancel order and return updated order`() {
        every { orderService.cancelOrder(1L) } returns buildOrderResponse(status = OrderStatus.CANCELLED)

        mockMvc.patch("/api/orders/1/cancel").andExpect {
            status { isOk() }
            jsonPath("$.status") { value("CANCELLED") }
        }
    }

    @Test
    fun `should return 409 when cancelling non-cancellable order`() {
        every { orderService.cancelOrder(1L) } throws
            OrderCancellationException(1L, OrderStatus.SHIPPED)

        mockMvc.patch("/api/orders/1/cancel").andExpect {
            status { isConflict() }
            jsonPath("$.status") { value(409) }
            jsonPath("$.error") { value("Conflict") }
        }
    }

    @Test
    fun `should return 404 when cancelling non-existent order`() {
        every { orderService.cancelOrder(99L) } throws OrderNotFoundException(99L)

        mockMvc.patch("/api/orders/99/cancel").andExpect {
            status { isNotFound() }
            jsonPath("$.status") { value(404) }
        }
    }

    // --- Receipt endpoint tests ---

    private fun buildReceiptResponse(
        paymentInfo: PaymentInfo? = PaymentInfo.CreditCard("4242", "VISA"),
        discount: BigDecimal? = BigDecimal("1.00"),
        issuedAt: Instant = Instant.parse("2024-01-15T10:30:00Z")
    ) = ReceiptResponse(
        orderId = 1L,
        customerEmail = "test@example.com",
        items = listOf(
            ReceiptItemResponse(
                productName = "Widget",
                quantity = 2,
                unitPrice = BigDecimal("10.00"),
                discount = discount,
                lineTotal = BigDecimal("19.00")
            )
        ),
        subtotal = BigDecimal("19.00"),
        total = BigDecimal("19.00"),
        paymentInfo = paymentInfo,
        issuedAt = issuedAt
    )

    @Test
    fun `should return receipt with correct calculation`() {
        every { orderService.getReceipt(1L) } returns buildReceiptResponse()

        mockMvc.get("/api/orders/1/receipt").andExpect {
            status { isOk() }
            jsonPath("$.orderId") { value(1) }
            jsonPath("$.customerEmail") { value("test@example.com") }
            jsonPath("$.items[0].productName") { value("Widget") }
            jsonPath("$.items[0].quantity") { value(2) }
            jsonPath("$.items[0].unitPrice") { value(10.0) }
            jsonPath("$.items[0].discount") { value(1.0) }
            jsonPath("$.items[0].lineTotal") { value(19.0) }
            jsonPath("$.subtotal") { value(19.0) }
            jsonPath("$.total") { value(19.0) }
        }
    }

    @Test
    fun `should return receipt with credit card payment info`() {
        every { orderService.getReceipt(1L) } returns buildReceiptResponse(
            paymentInfo = PaymentInfo.CreditCard("4242", "VISA")
        )

        mockMvc.get("/api/orders/1/receipt").andExpect {
            status { isOk() }
            jsonPath("$.paymentInfo.type") { value("credit_card") }
            jsonPath("$.paymentInfo.last4") { value("4242") }
            jsonPath("$.paymentInfo.brand") { value("VISA") }
        }
    }

    @Test
    fun `should return receipt with bank transfer payment info`() {
        every { orderService.getReceipt(1L) } returns buildReceiptResponse(
            paymentInfo = PaymentInfo.BankTransfer("DE89370400440532013000")
        )

        mockMvc.get("/api/orders/1/receipt").andExpect {
            status { isOk() }
            jsonPath("$.paymentInfo.type") { value("bank_transfer") }
            jsonPath("$.paymentInfo.iban") { value("DE89370400440532013000") }
        }
    }

    @Test
    fun `should return receipt with null discount for item without discount`() {
        every { orderService.getReceipt(1L) } returns buildReceiptResponse(discount = null)

        mockMvc.get("/api/orders/1/receipt").andExpect {
            status { isOk() }
            jsonPath("$.items[0].discount") { isEmpty() }
        }
    }

    @Test
    fun `should return receipt with issuedAt in ISO 8601 format`() {
        val fixedInstant = Instant.parse("2024-01-15T10:30:00Z")
        every { orderService.getReceipt(1L) } returns buildReceiptResponse(issuedAt = fixedInstant)

        mockMvc.get("/api/orders/1/receipt").andExpect {
            status { isOk() }
            jsonPath("$.issuedAt") { value("2024-01-15T10:30:00Z") }
        }
    }

    @Test
    fun `should return 404 when getting receipt for non-existent order`() {
        every { orderService.getReceipt(99L) } throws OrderNotFoundException(99L)

        mockMvc.get("/api/orders/99/receipt").andExpect {
            status { isNotFound() }
            jsonPath("$.status") { value(404) }
        }
    }

    // --- Discount field behavior tests ---

    @Test
    fun `should create order with discount included in item`() {
        every { orderService.createOrder(any()) } returns buildOrderResponse()

        mockMvc.post("/api/orders") {
            contentType = MediaType.APPLICATION_JSON
            content = """
                {
                    "customerEmail": "test@example.com",
                    "items": [
                        {"productName": "Widget", "quantity": 2, "unitPrice": 10.00, "discount": 1.00}
                    ]
                }
            """.trimIndent()
        }.andExpect {
            status { isCreated() }
        }
    }

    @Test
    fun `should create order with explicit null discount`() {
        every { orderService.createOrder(any()) } returns buildOrderResponse()

        mockMvc.post("/api/orders") {
            contentType = MediaType.APPLICATION_JSON
            content = """
                {
                    "customerEmail": "test@example.com",
                    "items": [
                        {"productName": "Widget", "quantity": 2, "unitPrice": 10.00, "discount": null}
                    ]
                }
            """.trimIndent()
        }.andExpect {
            status { isCreated() }
        }
    }

    @Test
    fun `should create order with absent discount field`() {
        every { orderService.createOrder(any()) } returns buildOrderResponse()

        mockMvc.post("/api/orders") {
            contentType = MediaType.APPLICATION_JSON
            content = """
                {
                    "customerEmail": "test@example.com",
                    "items": [
                        {"productName": "Widget", "quantity": 2, "unitPrice": 10.00}
                    ]
                }
            """.trimIndent()
        }.andExpect {
            status { isCreated() }
        }
    }
}
