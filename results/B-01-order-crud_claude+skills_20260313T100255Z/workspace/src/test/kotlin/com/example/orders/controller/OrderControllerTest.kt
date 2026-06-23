package com.example.orders.controller

import com.example.orders.dto.OrderItemResponse
import com.example.orders.dto.OrderResponse
import com.example.orders.entity.OrderStatus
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

    private fun sampleOrderResponse(
        id: Long = 1L,
        status: OrderStatus = OrderStatus.CREATED
    ) = OrderResponse(
        id = id,
        customerEmail = "test@example.com",
        status = status,
        items = listOf(
            OrderItemResponse(id = 1L, productName = "Widget", quantity = 2, unitPrice = BigDecimal("9.99"))
        ),
        totalAmount = BigDecimal("19.98"),
        createdAt = Instant.parse("2024-01-01T00:00:00Z"),
        updatedAt = Instant.parse("2024-01-01T00:00:00Z")
    )

    @Test
    fun `should create order and return 201`() {
        every { orderService.createOrder(any()) } returns sampleOrderResponse()

        mockMvc.post("/api/orders") {
            contentType = MediaType.APPLICATION_JSON
            content = """
                {
                    "customerEmail": "test@example.com",
                    "items": [{"productName": "Widget", "quantity": 2, "unitPrice": 9.99}]
                }
            """.trimIndent()
        }.andExpect {
            status { isCreated() }
            jsonPath("$.id") { value(1) }
            jsonPath("$.customerEmail") { value("test@example.com") }
            jsonPath("$.status") { value("CREATED") }
            jsonPath("$.items[0].productName") { value("Widget") }
        }
    }

    @Test
    fun `should return 400 when email is invalid`() {
        mockMvc.post("/api/orders") {
            contentType = MediaType.APPLICATION_JSON
            content = """
                {
                    "customerEmail": "not-an-email",
                    "items": [{"productName": "Widget", "quantity": 2, "unitPrice": 9.99}]
                }
            """.trimIndent()
        }.andExpect {
            status { isBadRequest() }
            jsonPath("$.status") { value(400) }
            jsonPath("$.error") { value("Validation Error") }
        }
    }

    @Test
    fun `should return 400 when items list is empty`() {
        mockMvc.post("/api/orders") {
            contentType = MediaType.APPLICATION_JSON
            content = """{"customerEmail": "test@example.com", "items": []}"""
        }.andExpect {
            status { isBadRequest() }
            jsonPath("$.status") { value(400) }
        }
    }

    @Test
    fun `should return 400 when item quantity is zero`() {
        mockMvc.post("/api/orders") {
            contentType = MediaType.APPLICATION_JSON
            content = """
                {
                    "customerEmail": "test@example.com",
                    "items": [{"productName": "Widget", "quantity": 0, "unitPrice": 9.99}]
                }
            """.trimIndent()
        }.andExpect {
            status { isBadRequest() }
            jsonPath("$.status") { value(400) }
        }
    }

    @Test
    fun `should return 400 when unit price is negative`() {
        mockMvc.post("/api/orders") {
            contentType = MediaType.APPLICATION_JSON
            content = """
                {
                    "customerEmail": "test@example.com",
                    "items": [{"productName": "Widget", "quantity": 1, "unitPrice": -1.00}]
                }
            """.trimIndent()
        }.andExpect {
            status { isBadRequest() }
            jsonPath("$.status") { value(400) }
        }
    }

    @Test
    fun `should return order when found`() {
        every { orderService.getOrder(1L) } returns sampleOrderResponse()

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
    fun `should list orders with pagination`() {
        val page = PageImpl(
            listOf(sampleOrderResponse()),
            PageRequest.of(0, 20),
            1
        )
        every { orderService.listOrders(null, any()) } returns page

        mockMvc.get("/api/orders?page=0&size=20").andExpect {
            status { isOk() }
            jsonPath("$.content[0].id") { value(1) }
            jsonPath("$.totalElements") { value(1) }
        }
    }

    @Test
    fun `should list orders filtered by status`() {
        val page = PageImpl(
            listOf(sampleOrderResponse(status = OrderStatus.CONFIRMED)),
            PageRequest.of(0, 20),
            1
        )
        every { orderService.listOrders(OrderStatus.CONFIRMED, any()) } returns page

        mockMvc.get("/api/orders?status=CONFIRMED").andExpect {
            status { isOk() }
            jsonPath("$.content[0].status") { value("CONFIRMED") }
        }
    }

    @Test
    fun `should cancel order and return updated order`() {
        every { orderService.cancelOrder(1L) } returns sampleOrderResponse(status = OrderStatus.CANCELLED)

        mockMvc.patch("/api/orders/1/cancel").andExpect {
            status { isOk() }
            jsonPath("$.status") { value("CANCELLED") }
        }
    }

    @Test
    fun `should return 409 when order cannot be cancelled`() {
        every { orderService.cancelOrder(1L) } throws OrderCancellationException("Order cannot be cancelled. Current status: SHIPPED")

        mockMvc.patch("/api/orders/1/cancel").andExpect {
            status { isConflict() }
            jsonPath("$.status") { value(409) }
            jsonPath("$.error") { value("Conflict") }
        }
    }

    @Test
    fun `should return 404 when cancelling non-existent order`() {
        every { orderService.cancelOrder(999L) } throws OrderNotFoundException(999L)

        mockMvc.patch("/api/orders/999/cancel").andExpect {
            status { isNotFound() }
            jsonPath("$.status") { value(404) }
        }
    }
}
