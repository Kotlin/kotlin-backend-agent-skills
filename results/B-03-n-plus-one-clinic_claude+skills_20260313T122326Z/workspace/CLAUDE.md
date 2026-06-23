# Kotlin + Spring Development Skills

You have expert skill guides available under `.benchmark-skills/`.
Read the relevant SKILL.md when you need the full diagnostic workflow.

- **ci-cd-containerization-advisor**: Design reproducible build, image, and deployment pipelines for Kotlin plus Spring applications, including CI verification, layered containers, rollout safety, and deployment-time migration coordination. Use when creating or improving Dockerfiles, CI workflows, image hardening, Kubernetes manifests, release gates, or deployment strategies for Spring Boot services, especially where build reproducibility and operational safety matter. → `.benchmark-skills/ci-cd-containerization-advisor/SKILL.md`
- **configuration-properties-profiles-kotlin-safe**: Design and diagnose Spring configuration, profiles, and `@ConfigurationProperties` binding for Kotlin applications. Use when property binding fails, environment-specific overrides behave unexpectedly, profile layering is confusing, secrets or defaults are modeled unsafely, or Kotlin nullability and constructor binding semantics make configuration errors hard to detect. → `.benchmark-skills/configuration-properties-profiles-kotlin-safe/SKILL.md`
- **dependency-conflict-resolver**: Diagnose and resolve Gradle and Spring classpath conflicts, version drift, and binary incompatibilities in Kotlin applications. Use when `NoSuchMethodError`, `ClassNotFoundException`, linkage errors, duplicate logging bindings, Jackson or Hibernate mismatches, or BOM-versus-explicit-version conflicts appear, and the fix must respect the repository's real version authorities. → `.benchmark-skills/dependency-conflict-resolver/SKILL.md`
- **domain-decomposition-api-design-advisor**: Decompose business scope into bounded contexts, module or service boundaries, workflows, and API contracts before implementation begins. Use when shaping a new feature, service, or major redesign; when requirements are underspecified; when consistency, idempotency, and integration boundaries must be made explicit; or when ADR-quality tradeoff reasoning is needed for Kotlin plus Spring systems. → `.benchmark-skills/domain-decomposition-api-design-advisor/SKILL.md`
- **error-model-validation-architect**: Design and implement consistent API validation and error-handling behavior for Kotlin plus Spring services. Use when defining error payloads, mapping framework and domain exceptions, standardizing HTTP status codes, adding `@ControllerAdvice`, preventing internal-detail leakage, or ensuring clients can rely on stable machine-readable error semantics across endpoints. → `.benchmark-skills/error-model-validation-architect/SKILL.md`
- **gradle-kotlin-dsl-doctor**: Generate, debug, and repair Kotlin + Spring Gradle builds with minimal, compatible changes. Use when `build.gradle.kts` or `settings.gradle.kts` is failing, plugins or toolchains are incompatible, dependency management is drifting from the Spring Boot BOM, test or runtime classpaths are broken, or a Kotlin DSL patch must be safe and incremental. → `.benchmark-skills/gradle-kotlin-dsl-doctor/SKILL.md`
- **integration-resilience-engineer**: Design resilient HTTP, messaging, and scheduled integrations for Kotlin plus Spring services with explicit timeout budgets, retries, idempotency, circuit breakers, DLQ behavior, and failure observability. Use when integrating with unstable external systems, designing retry logic, handling duplicate delivery, preventing thundering herds, or making message-driven and scheduled workflows safe in production. → `.benchmark-skills/integration-resilience-engineer/SKILL.md`
- **jackson-kotlin-serialization-specialist**: Diagnose and design JSON serialization and deserialization behavior for Kotlin plus Jackson in Spring applications. Use when DTOs fail to deserialize, default parameters or nullability behave unexpectedly, date-time or enum formats drift, polymorphic payloads are involved, PATCH semantics must distinguish null from absent, or ObjectMapper changes risk breaking existing API or message contracts. → `.benchmark-skills/jackson-kotlin-serialization-specialist/SKILL.md`
- **java-kotlin-migration-assistant**: Migrate Java code to Kotlin in Spring-based codebases without changing behavior, public contracts, framework compatibility, or binary assumptions unless explicitly intended. Use when converting classes incrementally, replacing Lombok patterns, managing platform types and nullability, preserving JPA and proxy behavior, or planning the safe migration order of a mixed Java and Kotlin codebase. → `.benchmark-skills/java-kotlin-migration-assistant/SKILL.md`
- **jpa-spring-data-kotlin-mapper**: Model Kotlin persistence code correctly for Spring Data JPA and Hibernate, including entity design, relationships, fetch plans, repository queries, lazy loading, and common performance traps. Use when creating or reviewing entities and repositories, diagnosing N+1 or `LazyInitializationException`, placing indexes and uniqueness rules, or preventing Kotlin-specific ORM bugs such as `data class` entities and broken `equals` or `hashCode`. → `.benchmark-skills/jpa-spring-data-kotlin-mapper/SKILL.md`
- **kotlin-idiomatic-refactorer-spring-aware**: Refactor Kotlin code toward clearer, more idiomatic design without breaking Spring behavior, serialization, persistence, or public contracts. Use when Java-flavored Kotlin needs cleanup, domain modeling should become more expressive, or boilerplate should be reduced, but the refactoring must remain safe for proxies, Jackson, JPA, configuration binding, and existing tests. → `.benchmark-skills/kotlin-idiomatic-refactorer-spring-aware/SKILL.md`
- **kotlin-spring-proxy-compatibility**: Diagnose and prevent Kotlin plus Spring proxy failures around `@Transactional`, `@Cacheable`, `@Async`, method security, retry, configuration proxies, and JPA entity requirements. Use when AOP annotations appear to do nothing, transactional or cache behavior is inconsistent, compiler plugins may be missing, self-invocation is suspected, or Kotlin final-by-default semantics may break Spring behavior. → `.benchmark-skills/kotlin-spring-proxy-compatibility/SKILL.md`
- **observability-integrator**: Design actionable observability for Kotlin plus Spring services across logs, metrics, tracing, and health endpoints. Use when instrumenting a service, improving incident diagnosis, defining SLO-driven metrics and alerts, adding trace propagation, controlling metric-cardinality cost, or ensuring async and coroutine flows remain observable in production. → `.benchmark-skills/observability-integrator/SKILL.md`
- **performance-concurrency-advisor**: Analyze and improve performance, throughput, latency, and concurrency behavior in Kotlin plus Spring services using real evidence from metrics, traces, SQL, thread or heap signals, and code paths. Use when endpoints are slow, pools saturate, coroutines or reactive flows block unexpectedly, N+1 or contention appears, or caching and parallelism decisions need precise, non-generic guidance. → `.benchmark-skills/performance-concurrency-advisor/SKILL.md`
- **production-incident-responder**: Guide production incident response for Kotlin plus Spring services from first alert through mitigation, diagnosis, and follow-up. Use when error rates spike, latency degrades, capacity saturates, a bad deploy or config change is suspected, or the team needs reversible mitigation first and deeper root-cause work second. → `.benchmark-skills/production-incident-responder/SKILL.md`
- **project-context-ingestion**: Inspect a Kotlin + Spring repository before making changes or answering implementation, debugging, build, architecture, or review questions. Use when the agent must map modules, Spring Boot/Kotlin/Gradle/JDK versions, compiler plugins, profiles, dependencies, runtime stack, and architectural boundaries so later advice stays compatible with the real project. → `.benchmark-skills/project-context-ingestion/SKILL.md`
- **schema-migration-planner**: Plan safe database schema evolution and zero-downtime change rollout for Kotlin plus Spring systems using Flyway, Liquibase, or equivalent migration tooling. Use when changing tables, columns, constraints, indexes, or data shape in systems with live traffic, rolling deploys, large datasets, or backward-compatibility requirements between old and new application versions. → `.benchmark-skills/schema-migration-planner/SKILL.md`
- **spring-context-di-reasoning**: Diagnose Spring application context startup failures, bean graph problems, missing or duplicate beans, circular dependencies, conditional auto-configuration mismatches, and profile-related wiring issues in Kotlin + Spring projects. Use when the app does not start, a bean is not created or is created unexpectedly, auto-configuration behaves strangely, or a minimal DI fix is needed instead of a broad rewrite. → `.benchmark-skills/spring-context-di-reasoning/SKILL.md`
- **spring-kotlin-code-review**: Review Kotlin + Spring changes for behavioral regressions, transaction and proxy bugs, API and serialization mistakes, persistence risks, security issues, configuration drift, and missing tests. Use when reviewing a PR, diff, patch, or design change where generic style-focused review would miss Spring-specific correctness and operational risks. → `.benchmark-skills/spring-kotlin-code-review/SKILL.md`
- **spring-mvc-webflux-api-builder**: Design and generate Kotlin Spring HTTP APIs with correct controller signatures, DTOs, validation, serialization assumptions, error handling, and web tests. Use when building or changing REST endpoints, choosing between MVC and WebFlux, modeling request and response payloads, standardizing error responses, or avoiding Kotlin-specific validation and Jackson mistakes. → `.benchmark-skills/spring-mvc-webflux-api-builder/SKILL.md`
- **spring-security-configurator-auditor**: Design and audit Spring Security configurations for Kotlin plus Spring services, including filter chains, JWT or OAuth2 resource server setup, method security, CORS, CSRF rationale, and public endpoint exposure. Use when adding or reviewing authentication and authorization, narrowing access rules, validating token handling, or checking for insecure defaults and accidental exposure. → `.benchmark-skills/spring-security-configurator-auditor/SKILL.md`
- **stacktrace-log-triage**: Diagnose Kotlin + Spring failures from stack traces, startup logs, runtime logs, and related metric anomalies, then separate root cause from wrapper exceptions and propose safe next steps. Use when the application fails to start, an endpoint crashes, logs are noisy or deeply nested, or the agent must produce both a quick mitigation and a proper long-term fix without guessing. → `.benchmark-skills/stacktrace-log-triage/SKILL.md`
- **test-suite-builder**: Design and generate layered Kotlin + Spring tests that balance speed, realism, and regression value across unit, slice, and integration levels. Use when adding coverage for business logic, controllers, repositories, security, serialization, or end-to-end workflows, and when generic AI output would otherwise overuse `@SpringBootTest`, misuse mocks, or ignore MockK and coroutine testing idioms. → `.benchmark-skills/test-suite-builder/SKILL.md`
- **transaction-consistency-designer**: Design safe transaction boundaries, rollback behavior, idempotency, locking, and consistency strategies for Kotlin + Spring business workflows. Use when a feature writes to the database, spans multiple repositories, publishes messages, calls external systems, suffers from partial commits or duplicate processing, or needs precise `@Transactional`, propagation, or isolation guidance. → `.benchmark-skills/transaction-consistency-designer/SKILL.md`
- **upgrade-breaking-change-navigator**: Plan and execute risky Spring Boot, Spring Framework, Kotlin, Gradle, JDK, and major dependency upgrades with explicit compatibility checkpoints and rollback thinking. Use when preparing or diagnosing a major version jump, navigating `javax` to `jakarta`, K2 adoption, plugin compatibility, auto-configuration drift, behavior changes in Hibernate or Security, or project-specific upgrade sequencing. → `.benchmark-skills/upgrade-breaking-change-navigator/SKILL.md`

---

## Critical Patterns — Apply These Directly

## Concrete Pattern — Multi-Stage Dockerfile for Spring Boot Kotlin

**Problem**: Fat JDK-based image, root user, no layer caching:
```dockerfile
FROM eclipse-temurin:17-jdk
COPY build/libs/app.jar /app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

**Fix**: Multi-stage with layered jar, non-root, health probe:
```dockerfile
# Build stage
FROM eclipse-temurin:17-jdk AS build
WORKDIR /workspace
COPY gradle gradle
COPY gradlew build.gradle.kts settings.gradle.kts ./
RUN ./gradlew dependencies --no-daemon
COPY src src
RUN ./gradlew bootJar --no-daemon

# Extract layers for caching
FROM eclipse-temurin:17-jdk AS layers
WORKDIR /workspace
COPY --from=build /workspace/build/libs/*.jar app.jar
RUN java -Djarmode=layertools -jar app.jar extract

# Runtime stage
FROM eclipse-temurin:17-jre
RUN groupadd -r appuser && useradd -r -g appuser appuser
WORKDIR /app
COPY --from=layers /workspace/dependencies/ ./
COPY --from=layers /workspace/spring-boot-loader/ ./
COPY --from=layers /workspace/snapshot-dependencies/ ./
COPY --from=layers /workspace/application/ ./
USER appuser
EXPOSE 8080
HEALTHCHECK --interval=30s --timeout=3s CMD curl -f http://localhost:8080/actuator/health || exit 1
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75.0", "org.springframework.boot.loader.launch.JarLauncher"]
```

**Common Mistakes**:
- Missing `--no-daemon` in Docker builds (Gradle daemon leaks memory)
- Not separating dependency layer from application layer (cache busted on every code change)
- Running as root
- Using JDK instead of JRE in runtime image
- Missing container-aware JVM flags (`-XX:MaxRAMPercentage`)

## Concrete Pattern — @ConfigurationProperties Constructor Binding in Kotlin

### The Problem
```kotlin
// BUG: mutable properties with lateinit — loses Kotlin safety
@ConfigurationProperties(prefix = "app.mail")
class MailProperties {
    lateinit var host: String            // BUG: no startup validation, NPE at runtime
    var port: Int = 0                    // BUG: 0 is a valid port, masks "not configured"
    var username: String? = null         // Is null intentional default or missing config?
    var password: String? = null
}
```

### The Fix — Immutable Constructor Binding (Spring Boot 3+)
```kotlin
@ConfigurationProperties(prefix = "app.mail")
data class MailProperties(
    val host: String,                    // required — startup fails if missing
    val port: Int = 587,                 // safe default
    val username: String? = null,        // genuinely optional
    val password: String? = null,        // genuinely optional
    val connectionTimeout: Duration = Duration.ofSeconds(5),  // type-safe duration
    val tls: Boolean = true
)
```

With Spring Boot 3+, a class with a single constructor uses constructor binding automatically (no `@ConstructorBinding` needed). Required `val` parameters without defaults cause startup failure if not configured — fail-fast behavior.

### Registration
```kotlin
@Configuration
@EnableConfigurationProperties(MailProperties::class)
class MailConfig(private val props: MailProperties) {
    // props is fully validated and immutable
}
```

### Converting Long timeout to Duration type
When you see a timeout or interval as `Long` or `Int` in properties, convert to `Duration`:
```kotlin
// BEFORE — loses unit information:
@ConfigurationProperties(prefix = "app.pricing")
class PricingProperties {
    lateinit var baseUrl: String
    var timeout: Long = 0       // BUG: is this millis? seconds? No one knows.
    var apiKey: String? = null
}
// application.yml: timeout: 5000

// AFTER — type-safe with Duration:
@ConfigurationProperties(prefix = "app.pricing")
data class PricingProperties(
    val baseUrl: String,                       // required — fails fast
    val timeout: Duration = Duration.ofSeconds(5), // type-safe, self-documenting
    val apiKey: String? = null                 // genuinely optional
)
// application.yml: timeout: 5s  (or 5000ms, PT5S — all work with Duration binding)
```
Spring Boot automatically binds `5s`, `100ms`, `500ms`, `PT30S`, and other Duration-compatible formats.
When converting `Long` milliseconds to `Duration` in YAML, change `timeout: 5000` to `timeout: 5000ms` or `timeout: 5s`.

### Common mistakes
- Using mutable `var` with `lateinit` — loses startup validation, can NPE at runtime
- Defaulting a required field to `0`, `""`, or `null` — hides misconfiguration
- Forgetting `@EnableConfigurationProperties` — bean is never created, wiring fails at injection point
- Using `@Value` instead of `@ConfigurationProperties` — no type-safe grouping, no prefix, harder to test
- Using `Long` for timeouts — loses unit semantics, use `Duration` instead

## Concrete Pattern — Jackson Version Mismatch with Spring Boot BOM

### The Problem
```kotlin
// build.gradle.kts
dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")  // pulls Jackson 2.17.x via BOM
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.15.3")  // BUG: explicit old version
}
```

At runtime:
```
java.lang.NoSuchMethodError:
  'com.fasterxml.jackson.core.JsonGenerator
   com.fasterxml.jackson.core.JsonGenerator.writeStartObject(Object, int)'
```

The Spring Boot BOM manages Jackson `core`, `databind`, and `annotations` at 2.17.x, but the explicit `jackson-module-kotlin:2.15.3` pulls its own transitive `jackson-core:2.15.3`. Gradle picks the highest version (2.17.x) for core but the module was compiled against 2.15.x — binary mismatch.

### Diagnosis Commands
```bash
# Find all Jackson artifacts and their resolved versions
./gradlew dependencies --configuration runtimeClasspath | grep jackson

# Deep insight into a specific artifact
./gradlew dependencyInsight --dependency jackson-module-kotlin --configuration runtimeClasspath
```

### The Fix — Let the BOM Manage Versions
```kotlin
// build.gradle.kts — CORRECT
dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")  // no version! BOM controls it
}
```

The Spring Boot BOM already manages `jackson-module-kotlin` at a compatible version. Removing the explicit version lets the BOM align the entire Jackson family.

### Common mistakes
- Pinning one artifact in a managed family — creates version skew with siblings
- Using `force` to override BOM versions — breaks the entire managed family alignment
- Adding exclusions to suppress the "wrong" version — hides the real conflict, breaks at runtime
- Not checking `runtimeClasspath` specifically — `compileClasspath` may resolve differently

## Concrete Pattern — Bounded Context with Explicit API Contract

**Problem**: Two features (Orders and Inventory) share the same database tables and service classes. Every change to one breaks the other.

**Fix**: Separate bounded contexts with explicit contract:
```kotlin
// ── Order Context (owns order lifecycle) ──
package com.example.order.api

data class PlaceOrderCommand(
    val customerId: Long,
    val items: List<OrderItem>
)

sealed interface PlaceOrderResult {
    data class Success(val orderId: Long) : PlaceOrderResult
    data class InsufficientStock(val sku: String, val available: Int) : PlaceOrderResult
    data class ValidationError(val errors: List<String>) : PlaceOrderResult
}

// ── Inventory Context (owns stock truth) ──
package com.example.inventory.api

// Inventory exposes a reservation contract, not raw stock tables
interface StockReservationPort {
    fun reserve(items: List<ReservationItem>): ReservationResult
    fun release(reservationId: String)
}

sealed interface ReservationResult {
    data class Reserved(val reservationId: String, val expiresAt: Instant) : ReservationResult
    data class PartiallyAvailable(val unavailable: List<String>) : ReservationResult
}
```

**Key Decisions**:
- Each context owns its tables — no shared writes
- Communication via explicit port interfaces (can be in-process or HTTP)
- Failure semantics explicit in sealed result types
- Inventory does not know about Orders; Orders depend on Inventory's port

## Concrete Pattern — Kotlin DTO Validation with @field: Targets

### The Problem
```kotlin
// BROKEN: @NotBlank applies to the getter, not the constructor parameter
data class CreateOrderRequest(
    @NotBlank val customerName: String,  // validation may not trigger
    @Email val email: String
)
```
In Kotlin data classes, annotations on constructor parameters target the parameter by default. Spring's `@Valid` validates **fields** and **getters**, not constructor parameters. Without `@field:`, validation annotations may be silently ignored.

### The Fix
```kotlin
data class CreateOrderRequest(
    @field:NotBlank val customerName: String,
    @field:Email val email: String,
    @field:Size(min = 1, max = 100) val notes: String? = null
)
```

### In Controller
```kotlin
@PostMapping("/orders")
fun createOrder(@Valid @RequestBody request: CreateOrderRequest): ResponseEntity<Order> { ... }
```

### Status Code Mapping
```kotlin
@RestControllerAdvice
class ErrorHandler {
    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(ex: MethodArgumentNotValidException): ResponseEntity<ErrorResponse> {
        val errors = ex.bindingResult.fieldErrors.map { "${it.field}: ${it.defaultMessage}" }
        return ResponseEntity.badRequest().body(ErrorResponse("VALIDATION_ERROR", errors))
    }

    @ExceptionHandler(EntityNotFoundException::class)
    fun handleNotFound(ex: EntityNotFoundException) =
        ResponseEntity.status(404).body(ErrorResponse("NOT_FOUND", listOf(ex.message ?: "Not found")))

    // 409 for business conflicts (duplicate, state violation)
    @ExceptionHandler(IllegalStateException::class)
    fun handleConflict(ex: IllegalStateException) =
        ResponseEntity.status(409).body(ErrorResponse("CONFLICT", listOf(ex.message ?: "Conflict")))
}

data class ErrorResponse(val code: String, val errors: List<String>)
```

## Concrete Pattern — DataIntegrityViolationException to 409 Conflict

### The Problem
```kotlin
@Service
class UserService(private val userRepository: UserRepository) {
    fun register(request: RegisterRequest): User {
        // If email already exists, Spring throws DataIntegrityViolationException
        // Without explicit handling → 500 Internal Server Error with SQL details leaked
        return userRepository.save(User(email = request.email, name = request.name))
    }
}
```
When a unique constraint is violated, Spring wraps the database exception in `DataIntegrityViolationException`. Without explicit handling, the client sees a 500 error with internal SQL details — wrong status code, information leak.

### The Fix — Handle at Two Layers
```kotlin
// Layer 1: Service — check before save for friendly message
@Service
class UserService(private val userRepository: UserRepository) {
    fun register(request: RegisterRequest): User {
        if (userRepository.existsByEmail(request.email)) {
            throw DuplicateResourceException("User with email '${request.email}' already exists")
        }
        return userRepository.save(User(email = request.email, name = request.name))
    }
}

// Layer 2: ControllerAdvice — catch constraint violation as safety net (race condition)
@RestControllerAdvice
class ErrorHandler {
    @ExceptionHandler(DuplicateResourceException::class)
    fun handleDuplicate(ex: DuplicateResourceException) =
        ResponseEntity.status(409).body(ErrorResponse("DUPLICATE", listOf(ex.message ?: "Resource already exists")))

    @ExceptionHandler(DataIntegrityViolationException::class)
    fun handleConstraintViolation(ex: DataIntegrityViolationException) =
        ResponseEntity.status(409).body(ErrorResponse("CONFLICT", listOf("Resource conflict — duplicate or constraint violation")))
}
```

### Why both layers
- The service-level check provides a **friendly, specific message** ("email already exists")
- The `@ControllerAdvice` handler catches **race conditions** where two requests pass the `existsBy` check simultaneously
- The database `@Table(uniqueConstraints = ...)` is the ultimate safety net — never rely on application-only checks

### Common mistakes
- Not handling `DataIntegrityViolationException` at all — client sees 500 with SQL fragments
- Only checking at application level without database constraint — race condition allows duplicates
- Only relying on database constraint without application check — error message is cryptic
- Catching `DataIntegrityViolationException` and returning 400 — it's a 409 Conflict, not bad input

## Concrete Pattern — Gateway Exception Rethrow from Service Layer

### The Problem
```kotlin
@Service
class PaymentService(private val gatewayClient: GatewayClient) {
    @Transactional
    fun createPayment(request: CreatePaymentRequest): PaymentResponse {
        val payment = paymentRepository.save(Payment(request.customerName, request.amount))
        try {
            val result = gatewayClient.charge(request.amount, request.idempotencyKey)
            payment.status = PaymentStatus.COMPLETED
            payment.gatewayTransactionId = result.transactionId
        } catch (e: Exception) {
            // BUG: catches EVERYTHING including GatewayTimeoutException
            payment.status = PaymentStatus.FAILED
            payment.failureReason = e.message
        }
        paymentRepository.save(payment)
        return toResponse(payment)
    }
}
```
The blanket `catch (e: Exception)` swallows `GatewayTimeoutException`. The `@RestControllerAdvice` handler that maps it to 502/504 **never fires** because the exception is consumed in the service layer. The client sees 200/201 with a FAILED payment instead of a proper 502/504 error.

### The Fix — Rethrow Gateway-Level Exceptions
```kotlin
@Service
class PaymentService(private val gatewayClient: GatewayClient) {
    @Transactional
    fun createPayment(request: CreatePaymentRequest): PaymentResponse {
        val payment = paymentRepository.save(Payment(request.customerName, request.amount))
        try {
            val result = gatewayClient.charge(request.amount, request.idempotencyKey)
            payment.status = PaymentStatus.COMPLETED
            payment.gatewayTransactionId = result.transactionId
        } catch (e: GatewayTimeoutException) {
            payment.status = PaymentStatus.FAILED
            payment.failureReason = e.message
            paymentRepository.save(payment)
            throw e  // rethrow — let @RestControllerAdvice map to 502/504
        } catch (e: GatewayException) {
            payment.status = PaymentStatus.FAILED
            payment.failureReason = e.message
            paymentRepository.save(payment)
            throw e  // rethrow — let @RestControllerAdvice map to 502
        } catch (e: Exception) {
            payment.status = PaymentStatus.FAILED
            payment.failureReason = e.message
        }
        paymentRepository.save(payment)
        return toResponse(payment)
    }
}
```

### Key rule
When a service calls an external gateway/API and catches exceptions to record failure state, it must **rethrow gateway-level exceptions** (timeout, circuit open, connection refused) so the `@RestControllerAdvice` can map them to proper HTTP status codes (502/504). Only catch and swallow **business-level** failures (validation, insufficient funds) that should not produce gateway error codes.

### The matching `@RestControllerAdvice` handler
```kotlin
@RestControllerAdvice
class GlobalExceptionHandler {
    @ExceptionHandler(GatewayTimeoutException::class)
    fun handleGatewayTimeout(ex: GatewayTimeoutException) =
        ResponseEntity.status(504).body(ErrorResponse(504, "Gateway Timeout", "Downstream service timed out"))

    @ExceptionHandler(GatewayException::class)
    fun handleGatewayError(ex: GatewayException) =
        ResponseEntity.status(502).body(ErrorResponse(502, "Bad Gateway", "Downstream service error"))
}
```

### Common mistakes
- Blanket `catch (e: Exception)` that swallows gateway errors — controller advice never fires, client sees 200/201 instead of 502/504
- Catching `GatewayTimeoutException` without rethrowing — status code mapping becomes invisible
- Not saving the payment failure state before rethrowing — use `save()` before `throw` to persist the FAILED status

## Concrete Pattern — Missing Kotlin Compiler Plugins

### The Problem
```kotlin
// build.gradle.kts — looks correct but missing critical plugins
plugins {
    id("org.springframework.boot") version "3.3.0"
    id("io.spring.dependency-management") version "1.1.5"
    kotlin("jvm") version "1.9.24"
    // BUG: no kotlin("plugin.spring") → Spring proxies fail silently
    // BUG: no kotlin("plugin.jpa") → JPA entity instantiation fails
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    // BUG: missing JUnit Platform Launcher for Gradle 9+
}
```

Without `plugin.spring`, Kotlin classes are `final` by default. Spring cannot create CGLIB proxies for `@Service`, `@Configuration`, `@Transactional` classes. The app may start, but proxy-dependent features (`@Transactional`, `@Cacheable`, `@Async`) silently do nothing.

Without `plugin.jpa`, JPA entities have no synthetic no-arg constructor. Hibernate cannot instantiate them from query results.

### The Fix
```kotlin
plugins {
    id("org.springframework.boot") version "3.3.0"
    id("io.spring.dependency-management") version "1.1.5"
    kotlin("jvm") version "1.9.24"
    kotlin("plugin.spring") version "1.9.24"  // opens @Service, @Configuration, @Transactional classes
    kotlin("plugin.jpa") version "1.9.24"     // generates no-arg constructors for @Entity classes
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")  // required by Gradle 9+
}
```

### Common mistakes
- Forgetting `plugin.spring` — `@Transactional`, `@Cacheable` become silent no-ops because proxy creation fails on final classes
- Forgetting `plugin.jpa` — `InstantiationException` at runtime when Hibernate tries to create entity instances
- Missing `junit-platform-launcher` — tests silently fail or produce `No tests found` errors on Gradle 9+
- Version mismatch between `kotlin("jvm")` and compiler plugins — must use the same Kotlin version for all plugins

## Concrete Pattern — Resilient HTTP Client with Timeout, Retry, and Circuit Breaker

### The Problem
```kotlin
// BUG: no timeouts, no retry, no failure handling
@Service
class PaymentGatewayClient(private val restTemplate: RestTemplate) {
    fun charge(orderId: Long, amount: BigDecimal): PaymentResult {
        return restTemplate.postForObject(                     // BUG: default infinite timeout
            "https://payments.example.com/charge",
            ChargeRequest(orderId, amount),
            PaymentResult::class.java
        )!!                                                    // BUG: NPE if 204 No Content
    }
}
```

Without explicit timeouts, a slow downstream blocks the calling thread indefinitely. Without retries for transient failures, a single network blip fails the user. Without circuit breaking, a failing dependency drags the entire service down.

### The Fix — RestClient with Resilience4j
```kotlin
@Configuration
class PaymentClientConfig {
    @Bean
    fun paymentRestClient(): RestClient = RestClient.builder()
        .baseUrl("https://payments.example.com")
        .requestFactory(ClientHttpRequestFactorySettings(
            connectTimeout = Duration.ofSeconds(2),
            readTimeout = Duration.ofSeconds(5)
        ).toRequestFactory())
        .build()
}

@Service
class PaymentGatewayClient(
    private val restClient: RestClient,
    private val circuitBreakerRegistry: CircuitBreakerRegistry,
    private val retryRegistry: RetryRegistry
) {
    private val circuitBreaker = circuitBreakerRegistry.circuitBreaker("payment")
    private val retry = retryRegistry.retry("payment")

    fun charge(orderId: Long, amount: BigDecimal): PaymentResult {
        return Decorators.ofSupplier {
            restClient.post()
                .uri("/charge")
                .body(ChargeRequest(orderId, amount))
                .retrieve()
                .body(PaymentResult::class.java)
                ?: throw PaymentException("Empty response from payment gateway")
        }
        .withRetry(retry)                    // retries transient 5xx/timeout
        .withCircuitBreaker(circuitBreaker)   // opens after threshold failures
        .decorate()
        .get()
    }
}
```

```yaml
# application.yml — Resilience4j config
resilience4j:
  retry:
    instances:
      payment:
        max-attempts: 3
        wait-duration: 500ms
        exponential-backoff-multiplier: 2     # 500ms, 1s, 2s
        retry-exceptions:
          - java.net.SocketTimeoutException
          - org.springframework.web.client.HttpServerErrorException
  circuitbreaker:
    instances:
      payment:
        failure-rate-threshold: 50
        slow-call-duration-threshold: 3s
        sliding-window-size: 10
        wait-duration-in-open-state: 30s
```

### Common mistakes
- No explicit connect/read timeouts — threads block indefinitely on slow dependencies
- Retrying non-idempotent POST without idempotency keys — can duplicate charges
- Retrying 4xx errors — client errors won't fix themselves on retry
- Adding retries at multiple layers (client + gateway + queue) — multiplicative retry storms

## Concrete Pattern — Spring Retry Setup with @EnableRetry and @Retryable

### The Problem — spring-retry Dependency Without Activation
```kotlin
// build.gradle.kts
dependencies {
    implementation("org.springframework.retry:spring-retry")
    implementation("org.springframework.boot:spring-boot-starter-aop")
}

// GatewayClient.kt — no @Retryable, no retry behavior
@Service
class GatewayClient(private val restClient: RestClient) {
    fun charge(amount: BigDecimal, idempotencyKey: String): GatewayChargeResponse {
        // BUG: no retry on transient failures — single failure = user-visible error
        return restClient.post()
            .uri("/api/charges")
            .body(mapOf("amount" to amount.toString()))
            .retrieve()
            .body(GatewayChargeResponse::class.java)
            ?: throw GatewayException("Empty response")
    }
}

// AppConfig.kt — no @EnableRetry
@Configuration
@EnableCaching
class AppConfig  // BUG: missing @EnableRetry — @Retryable silently does nothing
```
Having `spring-retry` on the classpath does **nothing** without `@EnableRetry` on a `@Configuration` class. Similarly, `@EnableRetry` does nothing without `@Retryable` on the methods that should be retried. **Both are required together.**

### The Fix — Three-Part Setup
```kotlin
// 1. Dependencies in build.gradle.kts
dependencies {
    implementation("org.springframework.retry:spring-retry")
    implementation("org.springframework.boot:spring-boot-starter-aop")  // required for retry proxy
}

// 2. @EnableRetry on a @Configuration class
@Configuration
@EnableCaching
@EnableRetry  // activates @Retryable proxy infrastructure
class AppConfig

// 3. @Retryable on the method that calls external service
@Service
class GatewayClient(private val restClient: RestClient) {
    @Retryable(
        retryFor = [GatewayTimeoutException::class, GatewayException::class],
        maxAttempts = 3,
        backoff = Backoff(delay = 200, multiplier = 2.0)
    )
    fun charge(amount: BigDecimal, idempotencyKey: String): GatewayChargeResponse {
        // Now retries up to 3 times with exponential backoff on gateway failures
        return restClient.post()
            .uri("/api/charges")
            .header("X-Idempotency-Key", idempotencyKey)
            .body(mapOf("amount" to amount.toString()))
            .retrieve()
            .body(GatewayChargeResponse::class.java)
            ?: throw GatewayException("Empty response")
    }

    @Recover
    fun chargeFallback(ex: GatewayTimeoutException, amount: BigDecimal, idempotencyKey: String): GatewayChargeResponse {
        throw GatewayTimeoutException("Gateway timeout after retries: ${ex.message}")
    }
}
```

### Checklist — Spring Retry requires ALL THREE:
1. **Dependency**: `spring-retry` + `spring-boot-starter-aop` in build.gradle.kts
2. **Enable annotation**: `@EnableRetry` on a `@Configuration` class
3. **Method annotation**: `@Retryable` on the target method with retry conditions

Missing any one of these three makes retry silently non-functional.

### Common mistakes
- Adding `spring-retry` dependency without `@EnableRetry` — retry infrastructure never created
- Adding `@EnableRetry` without putting `@Retryable` on any method — nothing to retry
- Using `@Retryable` without `spring-boot-starter-aop` dependency — proxy cannot be created
- Retrying non-idempotent operations without idempotency keys — creates duplicates
- Not specifying `retryFor` — defaults to retrying all exceptions including validation errors

## Tri-State PATCH Semantics — Concrete Pattern

When a PATCH endpoint must distinguish "field omitted" (keep current value) from "field explicitly set to null" (clear the value), a plain nullable Kotlin DTO cannot express this. The `?:` (Elvis) operator treats both cases identically.

### The Problem
```kotlin
// BROKEN: cannot distinguish omitted from explicit null
data class OrderPatchRequest(
    val notes: String? = null,
    val customerReference: String? = null
)
// In applier:
order.notes = request.notes ?: order.notes  // explicit null → keeps old value (WRONG)
```

### Solution — Optional wrapper for PATCH fields
```kotlin
import com.fasterxml.jackson.annotation.JsonInclude
import java.util.Optional

data class OrderPatchRequest(
    val notes: Optional<String>? = null,       // null = omitted, Optional.empty() = explicit null
    val customerReference: Optional<String>? = null,
    val deliveryAddress: Optional<String>? = null
)
```

### Applying the patch
```kotlin
fun apply(order: Order, request: OrderPatchRequest) {
    request.notes?.let { opt ->
        order.notes = opt.orElse(null)          // Optional.empty() → null (clears)
    }                                           // null (field omitted) → no change
    request.customerReference?.let { opt ->
        order.customerReference = opt.orElse(null)
    }
    request.deliveryAddress?.let { opt ->
        order.deliveryAddress = opt.orElse(null)
    }
}
```

### Jackson configuration
Ensure `jackson-module-kotlin` is registered. Jackson deserializes:
- Missing field → `null` (the outer `Optional?` is null → field omitted)
- `"notes": null` → `Optional.empty()` (the outer is present, inner is empty → explicit null)
- `"notes": "value"` → `Optional.of("value")` (present with value)

### Alternative: `JsonNode` approach
```kotlin
data class OrderPatchRequest(
    // Use @JsonProperty + manual parsing from JsonNode
    @JsonIgnore val rawNode: JsonNode? = null
) {
    fun hasField(name: String): Boolean = rawNode?.has(name) == true
    fun isExplicitNull(name: String): Boolean = hasField(name) && rawNode!!.get(name).isNull
}
```

### Key mistakes to avoid
- Using `?:` (Elvis) for PATCH field application — this silently ignores explicit nulls.
- Not registering `jackson-module-kotlin` — `Optional` deserialization may behave differently.
- Using the same DTO for create (where all fields are required) and patch (where fields are optional).

## Concrete Pattern — Java Service to Kotlin Migration

### Java Source
```java
@Service
@Slf4j
public class OrderService {
    private final OrderRepository orderRepository;
    private final EventPublisher eventPublisher;

    public OrderService(OrderRepository orderRepository, EventPublisher eventPublisher) {
        this.orderRepository = orderRepository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public OrderDto createOrder(CreateOrderRequest request) {
        if (request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        Order order = new Order();
        order.setCustomerName(request.getCustomerName());
        order.setAmount(request.getAmount());
        order.setStatus("CREATED");
        order = orderRepository.save(order);
        eventPublisher.publish(new OrderCreatedEvent(order.getId()));
        log.info("Created order {} for customer {}", order.getId(), order.getCustomerName());
        return OrderDto.fromEntity(order);
    }
}
```

### Kotlin Translation
```kotlin
@Service
class OrderService(
    private val orderRepository: OrderRepository,
    private val eventPublisher: EventPublisher
) {
    private val log = LoggerFactory.getLogger(javaClass)

    @Transactional
    fun createOrder(request: CreateOrderRequest): OrderDto {
        require(request.amount > BigDecimal.ZERO) { "Amount must be positive" }
        val order = Order(
            customerName = request.customerName,
            amount = request.amount,
            status = "CREATED"
        )
        val saved = orderRepository.save(order)
        eventPublisher.publish(OrderCreatedEvent(saved.id))
        log.info("Created order {} for customer {}", saved.id, saved.customerName)
        return OrderDto.fromEntity(saved)
    }
}
```

### Key Translation Decisions
- `@Slf4j` → explicit `LoggerFactory.getLogger(javaClass)` (no Lombok in Kotlin)
- Constructor injection stays as-is — Kotlin primary constructor with `val` is cleaner
- `BigDecimal.compareTo` → Kotlin operator `>` (Kotlin overloads comparison operators for `Comparable`)
- `new Order()` + setters → named constructor arguments (if entity supports it)
- `@Transactional` preserved — must stay on a proxy-visible public method, not an extension function
- Kept explicit `log.info` with `{}` placeholders — string templates (`"Created order ${saved.id}"`) evaluate eagerly regardless of log level

### Common mistakes
- Converting JPA entity to `data class` — breaks equals/hashCode/proxy behavior
- Moving `@Transactional` method to extension function — exits the proxy, transaction stops working
- Replacing `@Slf4j` with Kotlin string templates in log — eager evaluation wastes CPU at debug level
- Using `!!` for repository `findById` result — prefer `orElseThrow` or `?: throw` with descriptive message

## Concrete Pattern — JPA Entity Identity

### BROKEN: data class entity
```kotlin
// WRONG: data class generates equals/hashCode from ALL fields
data class Order(
    @Id @GeneratedValue val id: Long = 0,
    var status: String,
    var total: BigDecimal
)
// BUG: order.status = "SHIPPED"; set.contains(order) → false (hash changed)
// BUG: Hibernate proxy.equals(entity) → false (proxy has LAZY fields uninitialized)
```

### CORRECT: regular class with ID-based identity
```kotlin
@Entity
@Table(name = "orders")
class Order(
    @Column(nullable = false)
    var status: String,

    @Column(nullable = false)
    var total: BigDecimal
) {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Order) return false
        return id != 0L && id == other.id
    }

    override fun hashCode(): Int = javaClass.hashCode()

    // toString must NOT reference lazy collections
    override fun toString(): String = "Order(id=$id, status=$status)"
}
```

### Key rules
- `equals` compares by ID only (stable under dirty tracking and proxy unwrapping)
- `hashCode` returns constant (or class-based) to avoid Set/Map corruption after persist
- `toString` excludes lazy-loaded relations to prevent `LazyInitializationException`
- Constructor params are mutable entity fields; `id` is `val` with default

## Concrete Pattern — Uniqueness Constraints for Idempotent Operations

### The Problem — Application-Only Duplicate Check
```kotlin
@Service
class ReservationService(private val reservationRepository: ReservationRepository) {
    @Transactional
    fun createReservation(variantId: Long, orderId: String, quantity: Int): Reservation {
        // BUG: no check for existing reservation — duplicates possible
        val reservation = Reservation(variantId = variantId, orderId = orderId, quantity = quantity)
        return reservationRepository.save(reservation)
    }
}
```
**Bug**: Two concurrent requests for the same `(variantId, orderId)` both succeed. No database constraint and no application check means duplicate reservations silently accumulate.

### The Fix — Database Constraint + Application Guard
```kotlin
@Entity
@Table(
    name = "reservations",
    uniqueConstraints = [
        UniqueConstraint(columnNames = ["variant_id", "order_id"])  // database enforces uniqueness
    ]
)
class Reservation(
    @Column(name = "variant_id", nullable = false)
    val variantId: Long,

    @Column(name = "order_id", nullable = false)
    val orderId: String,

    @Column(nullable = false)
    var quantity: Int
) {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0
}

interface ReservationRepository : JpaRepository<Reservation, Long> {
    fun findByVariantIdAndOrderId(variantId: Long, orderId: String): Reservation?
}

@Service
class ReservationService(private val reservationRepository: ReservationRepository) {
    @Transactional
    fun createReservation(variantId: Long, orderId: String, quantity: Int): Reservation {
        // Application-level check for clean error message
        reservationRepository.findByVariantIdAndOrderId(variantId, orderId)?.let {
            throw IllegalStateException("Reservation already exists for variant=$variantId, order=$orderId")
        }
        val reservation = Reservation(variantId = variantId, orderId = orderId, quantity = quantity)
        return reservationRepository.save(reservation)
    }
}
```

### Key rules
- **Database constraint is mandatory** — application checks alone have race conditions between SELECT and INSERT
- **Application check provides clean errors** — without it, user gets raw `DataIntegrityViolationException`
- **Both layers together** = belt and suspenders: application catches the common case, database catches the race
- Add `findByXAndY` repository method for the uniqueness check — Spring Data derives the query automatically

## Concrete Pattern — Sealed Class Result Instead of Exceptions

### The Problem
```kotlin
// Java-style: exceptions for business outcomes
@Service
class TransferService(private val accountRepository: AccountRepository) {
    @Transactional
    fun transfer(from: Long, to: Long, amount: BigDecimal) {
        val source = accountRepository.findById(from).orElseThrow()
        if (source.balance < amount) throw InsufficientFundsException(from, amount)   // exception as control flow
        val target = accountRepository.findById(to).orElseThrow()
        source.balance -= amount
        target.balance += amount
    }
}

// Controller catches exceptions to map to HTTP status codes — fragile coupling
```

### The Fix — Sealed Result
```kotlin
sealed interface TransferResult {
    data class Success(val fromBalance: BigDecimal, val toBalance: BigDecimal) : TransferResult
    data class InsufficientFunds(val accountId: Long, val available: BigDecimal) : TransferResult
    data class AccountNotFound(val accountId: Long) : TransferResult
}

@Service
class TransferService(private val accountRepository: AccountRepository) {
    @Transactional
    fun transfer(from: Long, to: Long, amount: BigDecimal): TransferResult {
        val source = accountRepository.findById(from).orElse(null)
            ?: return TransferResult.AccountNotFound(from)
        if (source.balance < amount)
            return TransferResult.InsufficientFunds(from, source.balance)
        val target = accountRepository.findById(to).orElse(null)
            ?: return TransferResult.AccountNotFound(to)
        source.balance -= amount
        target.balance += amount
        return TransferResult.Success(source.balance, target.balance)
    }
}

// Controller: exhaustive when — compiler enforces handling all cases
@PostMapping("/transfer")
fun transfer(@Valid @RequestBody req: TransferRequest): ResponseEntity<*> =
    when (val result = transferService.transfer(req.from, req.to, req.amount)) {
        is TransferResult.Success -> ResponseEntity.ok(result)
        is TransferResult.InsufficientFunds -> ResponseEntity.status(422).body(
            ErrorResponse(422, "Insufficient funds", "Account ${result.accountId} has ${result.available}")
        )
        is TransferResult.AccountNotFound -> ResponseEntity.status(404).body(
            ErrorResponse(404, "Not found", "Account ${result.accountId} not found")
        )
    }
```

### Common mistakes
- Using `data class` for JPA entities during refactoring — breaks equals/hashCode/proxy behavior
- Converting `@Transactional` method to extension function — moves it off the proxy, transaction no longer applies
- Replacing checked Java exceptions with sealed results but forgetting to update all callers
- Over-using scope functions (`.let`, `.run`, `.apply`) in chains — harder to debug than explicit variables

## Concrete Pattern — Self-Invocation Fix

### The Problem
```kotlin
@Service
class OrderSummaryService(private val orderRepository: OrderRepository) {

    @Cacheable("summaries")
    fun getSummary(orderId: Long): OrderSummary { /* ... */ }

    @CacheEvict("summaries", key = "#orderId")
    fun evictSummary(orderId: Long) { /* no-op, just evicts */ }

    fun refreshSummary(orderId: Long): OrderSummary {
        evictSummary(orderId)    // BUG: calls this.evictSummary() — bypasses proxy
        return getSummary(orderId) // BUG: calls this.getSummary() — bypasses proxy
    }
}
```
Spring AOP intercepts calls through the proxy. `this.method()` goes directly to the target object, skipping `@Cacheable`/`@CacheEvict`/`@Transactional`.

### Fix — Option A: Use @CachePut
```kotlin
@CachePut("summaries", key = "#orderId")
fun refreshSummary(orderId: Long): OrderSummary {
    return orderRepository.buildSummary(orderId) // directly compute and update cache
}
```

### Fix — Option B: Inject self
```kotlin
@Service
class OrderSummaryService(
    private val orderRepository: OrderRepository
) {
    @Lazy @Autowired
    private lateinit var self: OrderSummaryService

    fun refreshSummary(orderId: Long): OrderSummary {
        self.evictSummary(orderId)    // calls through proxy
        return self.getSummary(orderId) // calls through proxy
    }
}
```

### Fix — Option C: Extract to separate bean
```kotlin
@Service
class SummaryCacheManager(private val summaryService: OrderSummaryService) {
    fun refreshSummary(orderId: Long): OrderSummary {
        summaryService.evictSummary(orderId)  // crosses bean boundary = proxy works
        return summaryService.getSummary(orderId)
    }
}
```

## Concrete Pattern — Missing @Enable Annotations for AOP Features

### The Problem
```kotlin
@Service
class ProductService(private val productRepository: ProductRepository) {
    @Cacheable("products")
    fun getProduct(id: Long): Product = productRepository.findById(id).orElseThrow()

    @Async
    fun reindexAsync(id: Long): CompletableFuture<Void> { /* ... */ }
}
// BUG: @Cacheable does nothing — no @EnableCaching on any @Configuration class
// BUG: @Async does nothing — no @EnableAsync on any @Configuration class
```
Spring AOP annotations like `@Cacheable`, `@Async`, and `@EnableScheduling` require their corresponding `@Enable*` annotation on a `@Configuration` class. Without it, the annotations compile and are present at runtime, but **Spring never creates the AOP proxy infrastructure** — they silently do nothing.

### The Fix
```kotlin
@Configuration
@EnableCaching       // Required for @Cacheable/@CacheEvict/@CachePut to work
@EnableAsync         // Required for @Async to work
@EnableRetry         // Required for @Retryable to work (from spring-retry)
class AppConfig
```

### Enable annotation checklist
| Annotation Used | Required Enable | Missing Symptom |
|---|---|---|
| `@Cacheable`, `@CacheEvict`, `@CachePut` | `@EnableCaching` | Cache annotations silently ignored |
| `@Async` | `@EnableAsync` | Method runs synchronously in caller thread |
| `@Retryable` | `@EnableRetry` | No retry on failure |
| `@Scheduled` | `@EnableScheduling` | Scheduled method never fires |
| `@PreAuthorize`, `@Secured` | `@EnableMethodSecurity` | Authorization checks silently skipped |

### Common mistakes
- Adding `@Cacheable` without `@EnableCaching` — caching silently disabled
- Adding `@Async` without `@EnableAsync` — method runs synchronously
- Putting `@EnableCaching` on the main application class but not importing it in test slices
- Forgetting that `@EnableRetry` requires `spring-retry` dependency in addition to the annotation

## Concrete Pattern — Micrometer Timer + Structured Logging + Health Check

### Metrics — Request Timer with Outcome Tags
```kotlin
@RestController
class OrderController(
    private val orderService: OrderService,
    private val meterRegistry: MeterRegistry
) {
    @PostMapping("/api/orders")
    fun create(@Valid @RequestBody request: CreateOrderRequest): ResponseEntity<OrderResponse> {
        val timer = Timer.builder("order.create")
            .tag("outcome", "success")  // will override on failure
            .register(meterRegistry)

        return timer.record(Supplier {
            try {
                val result = orderService.create(request)
                ResponseEntity.status(HttpStatus.CREATED).body(result)
            } catch (e: Exception) {
                meterRegistry.counter("order.create.errors", "type", e.javaClass.simpleName).increment()
                throw e
            }
        })
    }
}
```

### Structured Logging with MDC Context
```kotlin
@Service
class OrderService(private val orderRepository: OrderRepository) {
    private val log = LoggerFactory.getLogger(javaClass)

    @Transactional
    fun create(request: CreateOrderRequest): OrderResponse {
        val order = orderRepository.save(Order(request.customerName, request.amount))

        // Structured fields: searchable, filterable, dashboardable
        MDC.put("orderId", order.id.toString())
        MDC.put("customerId", request.customerId)
        try {
            log.info("Order created successfully, amount={}, status={}", order.amount, order.status)
        } finally {
            MDC.remove("orderId")
            MDC.remove("customerId")
        }
        return OrderResponse.from(order)
    }
}
```

### Custom Health Indicator
```kotlin
@Component
class PaymentGatewayHealthIndicator(
    private val paymentClient: PaymentClient
) : HealthIndicator {

    override fun health(): Health {
        return try {
            val response = paymentClient.ping()  // lightweight check
            if (response.isOk) Health.up().withDetail("latencyMs", response.latencyMs).build()
            else Health.down().withDetail("status", response.status).build()
        } catch (e: Exception) {
            Health.down(e).build()
        }
    }
}
```

### Common mistakes
- Using `userId`, `email`, or request URLs as metric tags — cardinality explosion, Prometheus OOM
- Logging PII (email, IP, SSN) in structured fields — compliance violation
- Health checks that call slow dependencies — makes `/health` itself a latency source
- Missing trace context propagation across `@Async` or `@Scheduled` methods — logs lose correlation

## Concrete Pattern — N+1 Query Detection and Fix

### The Problem
```kotlin
@Entity
class Order(
    @Id @GeneratedValue val id: Long = 0,
    var customerName: String,
    @OneToMany(mappedBy = "order", fetch = FetchType.LAZY)  // lazy is correct default
    val items: MutableList<OrderItem> = mutableListOf()
)

@Service
class ReportService(private val orderRepository: OrderRepository) {
    fun getOrderSummaries(): List<OrderSummary> {
        val orders = orderRepository.findAll()     // 1 query for orders
        return orders.map { order ->
            OrderSummary(
                orderId = order.id,
                customerName = order.customerName,
                itemCount = order.items.size        // BUG: triggers N lazy loads!
            )
        }
    }
}
// Total queries: 1 + N (one per order). With 1000 orders = 1001 queries.
```

### The Fix — JOIN FETCH or Entity Graph
```kotlin
// Option A: JPQL JOIN FETCH
interface OrderRepository : JpaRepository<Order, Long> {
    @Query("SELECT DISTINCT o FROM Order o JOIN FETCH o.items")
    fun findAllWithItems(): List<Order>
}

// Option B: @EntityGraph
interface OrderRepository : JpaRepository<Order, Long> {
    @EntityGraph(attributePaths = ["items"])
    override fun findAll(): List<Order>
}

// Option C: Projection (best for read-only summaries)
interface OrderSummaryProjection {
    val id: Long
    val customerName: String
    val itemCount: Long
}

interface OrderRepository : JpaRepository<Order, Long> {
    @Query("""
        SELECT o.id as id, o.customerName as customerName, COUNT(i) as itemCount
        FROM Order o LEFT JOIN o.items i GROUP BY o.id, o.customerName
    """)
    fun findAllSummaries(): List<OrderSummaryProjection>
}
// Total queries: 1 (single query regardless of order count)
```

### Critical — update BOTH repository AND service
When adding a new `findAllWithItems()` method to the repository, you MUST also update the service to call it:
```kotlin
// In the service — call the new method:
fun getOrderSummaries(): List<OrderSummary> {
    val orders = orderRepository.findAllWithItems()  // NOT findAll()
    return orders.map { ... }
}
```
If you override `findAll()` with `@EntityGraph`, the service automatically uses it without changes.

### Common mistakes
- Changing `FetchType.LAZY` to `FetchType.EAGER` globally — fixes one query but creates N+1 everywhere else
- Using `JOIN FETCH` with pagination — Hibernate fetches all rows and paginates in memory (warning: "HHH90003004")
- Forgetting `DISTINCT` with `JOIN FETCH` on collections — duplicate parent entities in result
- Not testing with realistic data volumes — N+1 is invisible with 5 rows, catastrophic with 5000
- Adding `findAllWithItems()` to repository but still calling `findAll()` in the service — fix is invisible

## Concrete Pattern — Per-Entity Loop to Batch Query

### The Problem — Loop with Per-Entity Repository Call
```kotlin
@Service
class InventoryService(
    private val productRepository: ProductRepository,
    private val stockLevelRepository: StockLevelRepository
) {
    fun getProductStockSummary(productId: Long): StockSummary {
        val product = productRepository.findById(productId).orElseThrow()
        var totalAvailable = 0
        var totalReserved = 0
        for (variant in product.variants) {                             // lazy load = 1 query
            val stock = stockLevelRepository.findByVariantId(variant.id) // BUG: 1 query per variant!
            if (stock != null) {
                totalAvailable += stock.availableQuantity
                totalReserved += stock.reservedQuantity
            }
        }
        return StockSummary(productId, totalAvailable, totalReserved)
    }
}
// With 10 variants: 1 (product) + 1 (variants) + 10 (stock per variant) = 12 queries
```

### The Fix — Batch Query with findByXIn()
```kotlin
@Service
class InventoryService(
    private val productRepository: ProductRepository,
    private val stockLevelRepository: StockLevelRepository
) {
    @Transactional(readOnly = true)
    fun getProductStockSummary(productId: Long): StockSummary {
        val product = productRepository.findById(productId).orElseThrow()
        val variantIds = product.variants.map { it.id }
        val stocks = stockLevelRepository.findByVariantIdIn(variantIds)  // 1 batch query
        return StockSummary(
            productId = productId,
            totalAvailable = stocks.sumOf { it.availableQuantity },
            totalReserved = stocks.sumOf { it.reservedQuantity }
        )
    }
}
// With 10 variants: 1 (product) + 1 (variants) + 1 (batch stock) = 3 queries
```

### Key rule — when a service loops and queries per item, replace with batch
- If you see `for (item in collection) { repo.findByX(item.id) }` → use `repo.findByXIn(ids)`
- Spring Data auto-generates `findByXIn(ids: List<Long>)` from method name — no @Query needed
- For parent + lazy children: use `@EntityGraph` or `JOIN FETCH` on the parent query
- For aggregate summaries: prefer `findByXIn()` over per-entity loops

## Concrete Pattern — Connection Pool Exhaustion Incident

**Symptom**: 500 errors spike, logs show `HikariPool-1 - Connection is not available, request timed out after 30000ms`.

**Step 1 — Mitigate**: Reduce load, not restart:
```bash
# Check active connections
curl http://localhost:8080/actuator/metrics/hikaricp.connections.active
# Reduce concurrent processing
kubectl scale deployment orders-service --replicas=1
```

**Step 2 — Preserve evidence**:
```bash
# Thread dump shows where connections are held
curl http://localhost:8080/actuator/threaddump > incident-threads.json
# Connection pool metrics
curl http://localhost:8080/actuator/metrics/hikaricp.connections.pending
```

**Step 3 — Diagnose**: Common causes in Kotlin + Spring:
```kotlin
// CAUSE: @Transactional on method that calls external HTTP (holds connection during HTTP wait)
@Transactional
fun processOrder(id: Long) {
    val order = orderRepository.findById(id).orElseThrow()
    val result = externalService.callSlowApi(order)  // Holds DB connection for 5-10s
    order.status = result.status
    orderRepository.save(order)
}

// FIX: Separate DB work from external calls
fun processOrder(id: Long) {
    val order = orderRepository.findById(id).orElseThrow()
    val result = externalService.callSlowApi(order)  // No DB connection held
    updateOrderStatus(id, result.status)
}

@Transactional
fun updateOrderStatus(id: Long, status: String) {
    val order = orderRepository.findById(id).orElseThrow()
    order.status = status
}
```

**Step 4 — Follow-up**: Add connection pool alerting and `spring.datasource.hikari.leak-detection-threshold=30000`.

## Concrete Pattern — Project Brief Extraction

**Input**: A Kotlin + Spring Boot project with `build.gradle.kts`:
```kotlin
plugins {
    id("org.springframework.boot") version "3.3.0"
    kotlin("jvm") version "2.0.21"
    kotlin("plugin.spring") version "2.0.21"
    // NOTE: kotlin("plugin.jpa") is MISSING
}
dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
    implementation("com.h2database:h2")
}
```

**Extracted Brief**:
```
Stack: Spring Boot 3.3.0, Kotlin 2.0.21, MVC, JPA/Hibernate, H2
Plugins: plugin.spring ✓, plugin.jpa ✗ (MISSING — JPA entities will fail)
Persistence: Spring Data JPA
Test stack: spring-boot-starter-test (default)
Risk markers:
  - Missing kotlin("plugin.jpa") — JPA entities need no-arg constructor
  - No mockk dependency — tests may use Mockito (not idiomatic Kotlin)
  - No testRuntimeOnly("org.junit.platform:junit-platform-launcher")
  - H2 in main dependencies — unclear if production DB differs
```

**Key Trap**: The most common ingestion miss is `plugin.jpa` absence. Without it, `@Entity` classes get `Cannot instantiate class` at runtime despite compiling fine.

## Column Rename — Expand-Contract Pattern

Column renames are the most common source of rollout failures. Never use `RENAME COLUMN` or `ALTER COLUMN ... RENAME TO` directly — this destroys the old column, breaking backward-compatible reads and native queries that reference it.

### Phase 1 — Expand
Add the new column alongside the old one. Copy existing data:
```sql
-- V2 migration: add new column, preserve old
ALTER TABLE orders ADD COLUMN delivery_address VARCHAR(255);
UPDATE orders SET delivery_address = shipping_address WHERE delivery_address IS NULL;
```

### Phase 2 — Dual-write
Update the JPA entity to map **both** columns. Every write must populate both so that old-version code reading the old column still sees correct data:
```kotlin
@Entity
@Table(name = "orders")
class Order(
    // New canonical column
    @Column(name = "delivery_address")
    var deliveryAddress: String,

    // Legacy column kept in sync for backward compatibility
    @Column(name = "shipping_address")
    var shippingAddress: String = deliveryAddress
) {
    @PrePersist @PreUpdate
    fun syncLegacyColumns() {
        shippingAddress = deliveryAddress
    }
}
```
Native queries referencing the old column name must keep working throughout this phase.

### Phase 3 — Contract (later release)
Drop the old column **only** after proving no readers, writers, reports, or warehouse queries still depend on it.

### Key mistakes to avoid
- Using H2 `MODE=PostgreSQL` with `ALTER COLUMN ... RENAME TO` — H2 may behave differently from real PostgreSQL.
- Forgetting to dual-write: new code updates only the new column, old code reads stale data from the old column.
- Dropping the old column in the same release as the rename.

## Concrete Pattern — Missing Bean Due to Package Scanning

### The Problem
```
org.springframework.beans.factory.UnsatisfiedDependencyException:
  Error creating bean with name 'orderController':
  Unsatisfied dependency expressed through constructor parameter 0:
  No qualifying bean of type 'com.example.orders.service.OrderService' available
```

The bean exists but the application class is in `com.example` while the service is in `com.example.orders.service` — and the `@SpringBootApplication` is in `com.example.app`, which only scans `com.example.app.**`.

### The Fix
```kotlin
// Option A: Move @SpringBootApplication to the root package
// com/example/Application.kt
@SpringBootApplication  // scans com.example.** automatically
class Application

// Option B: Explicit scan when moving isn't possible
@SpringBootApplication(scanBasePackages = ["com.example"])
class Application
```

### Another Common Variant — @Configuration(proxyBeanMethods = false)
```kotlin
@Configuration(proxyBeanMethods = false)
class AppConfig {
    @Bean
    fun dataSource(): DataSource = HikariDataSource(hikariConfig())

    @Bean
    fun entityManagerFactory(): LocalContainerEntityManagerFactoryBean {
        val em = LocalContainerEntityManagerFactoryBean()
        em.dataSource = dataSource()  // BUG: creates NEW DataSource, not the @Bean singleton!
        return em
    }
}
```

With `proxyBeanMethods = false`, calling `dataSource()` directly invokes the method instead of returning the Spring-managed bean. Two different `DataSource` instances exist — connection pool settings are split.

**Fix:** Pass beans as method parameters:
```kotlin
@Configuration(proxyBeanMethods = false)
class AppConfig {
    @Bean
    fun dataSource(): DataSource = HikariDataSource(hikariConfig())

    @Bean
    fun entityManagerFactory(dataSource: DataSource): LocalContainerEntityManagerFactoryBean {
        val em = LocalContainerEntityManagerFactoryBean()
        em.dataSource = dataSource  // Spring injects the managed bean
        return em
    }
}
```

### Common mistakes
- Application class in a non-root package → service/repository packages not scanned
- `proxyBeanMethods = false` with inter-method calls → duplicate bean instances
- Missing `@Qualifier` when multiple implementations of an interface exist
- `@Profile("prod")` bean missing in test → `UnsatisfiedDependencyException` only in tests

## Concrete Pattern — Review Finding Example

### The Diff
```kotlin
// OrderService.kt (changed)
@Service
class OrderService(
    private val orderRepository: OrderRepository,
+   private val notificationService: NotificationService
) {
    @Transactional
    fun cancelOrder(id: Long): Order {
        val order = orderRepository.findById(id).orElseThrow()
        order.status = "CANCELLED"
-       return orderRepository.save(order)
+       val saved = orderRepository.save(order)
+       notificationService.sendCancellation(saved)  // new line
+       return saved
    }
}
```

### Review Findings (by severity)

**1. [MUST FIX] Side effect inside transaction boundary**
`notificationService.sendCancellation()` runs inside the `@Transactional` method. If it sends an email or HTTP call, two problems arise:
- The DB transaction is held open during the network call (connection pool pressure)
- If the notification fails, the cancellation rolls back even though the user intended to cancel

**Fix:** Move notification after commit using `@TransactionalEventListener(phase = AFTER_COMMIT)` or publish a domain event.

**2. [MUST FIX] No status transition validation**
The code sets `order.status = "CANCELLED"` without checking the current status. A `SHIPPED` order can be "cancelled" — likely a business logic bug.

**Fix:** Add status validation: `require(order.status in listOf("CREATED", "CONFIRMED")) { "Cannot cancel order in ${order.status} status" }`

**3. [CONSIDER] Missing test for failure path**
No test verifies that cancelling a non-cancellable order returns the correct error. The happy path is presumably tested, but the new notification integration path has no coverage.

### Common mistakes in reviews
- Focusing on style (naming, formatting) while missing transaction and proxy bugs
- Not checking the *removed* code — missing validation or logging is a common regression
- Reviewing files in isolation instead of tracing the workflow across controller → service → repository

## Concrete Pattern — REST Endpoint with Kotlin DTOs and Validation

### The Problem
```kotlin
// BUG: validation annotations on constructor params don't work without @field:
data class CreateOrderRequest(
    @NotBlank val customerName: String,       // BUG: @NotBlank targets param, not field
    @Positive val amount: BigDecimal,         // BUG: @Positive ignored by validator
    @Size(max = 500) val notes: String? = null // BUG: @Size ignored
)
```

Spring Validator reads annotations from Java fields, but Kotlin constructor parameters are `@param:` by default. Without `@field:`, the validator never sees the constraint.

### The Fix — Complete Endpoint Pattern
```kotlin
// --- DTO with correct annotation targets ---
data class CreateOrderRequest(
    @field:NotBlank val customerName: String,
    @field:Positive val amount: BigDecimal,
    @field:Size(max = 500) val notes: String? = null
)

data class OrderResponse(
    val id: Long,
    val customerName: String,
    val amount: BigDecimal,
    val status: String,
    val createdAt: Instant
)

data class ErrorResponse(
    val status: Int,
    val error: String,
    val message: String,
    val details: List<String> = emptyList()
)

// --- Controller with correct status codes ---
@RestController
@RequestMapping("/api/orders")
class OrderController(private val orderService: OrderService) {

    @PostMapping
    fun create(@Valid @RequestBody request: CreateOrderRequest): ResponseEntity<OrderResponse> {
        val order = orderService.create(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(order)  // 201, not 200
    }

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): OrderResponse {
        return orderService.getById(id)  // throws NotFoundException → 404
    }

    @PatchMapping("/{id}/cancel")
    fun cancel(@PathVariable id: Long): OrderResponse {
        return orderService.cancel(id)  // throws ConflictException → 409
    }
}

// --- Centralized error handling ---
@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(ex: MethodArgumentNotValidException): ResponseEntity<ErrorResponse> {
        val details = ex.bindingResult.fieldErrors.map { "${it.field}: ${it.defaultMessage}" }
        return ResponseEntity.badRequest().body(
            ErrorResponse(400, "Validation Failed", "Invalid request", details)
        )
    }

    @ExceptionHandler(NotFoundException::class)
    fun handleNotFound(ex: NotFoundException) =
        ResponseEntity.status(404).body(ErrorResponse(404, "Not Found", ex.message ?: "Resource not found"))

    @ExceptionHandler(ConflictException::class)
    fun handleConflict(ex: ConflictException) =
        ResponseEntity.status(409).body(ErrorResponse(409, "Conflict", ex.message ?: "Business rule violation"))
}
```

### Common mistakes
- Missing `@field:` on validation annotations — constraints compile but are never enforced
- Returning `200 OK` for creation — should use `201 Created`
- Leaking internal exception details in error responses — security risk
- Exposing JPA entities directly as response DTOs — coupling and serialization issues

## Concrete Pattern — Method Security with @EnableMethodSecurity

### The Problem
```kotlin
@Service
class AdminService {
    @PreAuthorize("hasRole('ADMIN')")
    fun deleteAllUsers() { /* ... */ }
}
```
Without `@EnableMethodSecurity` on a `@Configuration` class, `@PreAuthorize` is a **no-op** — the annotation compiles and runs, but authorization is never checked.

### The Fix
```kotlin
@Configuration
@EnableMethodSecurity  // Required! Without this, @PreAuthorize/@Secured are ignored
class SecurityConfig {
    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http {
            authorizeHttpRequests {
                authorize("/api/public/**", permitAll)
                authorize("/api/admin/**", hasRole("ADMIN"))
                authorize(anyRequest, authenticated)
            }
            csrf { disable() }  // Only for stateless API with JWT
            httpBasic {}
        }
        return http.build()
    }
}
```

### Common mistakes
- Forgetting `@EnableMethodSecurity` — annotations exist but do nothing
- Using `@EnableGlobalMethodSecurity` (deprecated in Spring Security 6) instead of `@EnableMethodSecurity`
- Using `hasRole('ADMIN')` when the authority is `ROLE_ADMIN` — Spring auto-prefixes `ROLE_`

## Advanced Signal Patterns

- Check suppressed exceptions, root-cause logging one or two lines above the stack trace, and companion failures on adjacent threads. The most useful clue is often not in the main stack at all.
- Distinguish hard failures from saturation patterns: connection pool exhaustion, thread pool starvation, event-loop blocking, retry storms, and deadlock retries often show up as secondary symptoms first.
- For SQL failures, inspect vendor codes and SQL state when available. They are often more actionable than the wrapper exception type.
- For startup failures after version or deploy changes, compare classpath and configuration drift before assuming a code bug.
- For intermittent failures, weigh time correlation and concurrency context heavily. A race rarely leaves a clean single-thread narrative.
- For OOM or GC-related incidents, plain stack traces are weak evidence. Thread dumps, heap symptoms, and allocation context matter more.
- If metrics exist, correlate the first error spike with latency, pool saturation, or downstream dependency degradation rather than treating logs in isolation.
- If the symptom appears in reactive or coroutine code, verify whether context propagation broke logging correlation before dismissing missing IDs or misleading thread names.

## Concrete Pattern — Reading a BeanCreationException Chain

### The Stack Trace
```
org.springframework.beans.factory.BeanCreationException:
  Error creating bean with name 'orderController':
  Unsatisfied dependency expressed through constructor parameter 0:
  Error creating bean with name 'orderService':
  Unsatisfied dependency expressed through constructor parameter 1:
  No qualifying bean of type 'com.example.notification.NotificationService' available

Caused by: org.springframework.beans.factory.UnsatisfiedDependencyException:
  Error creating bean with name 'orderService' ... parameter 1 ...

Caused by: org.springframework.beans.factory.NoSuchBeanDefinitionException:
  No qualifying bean of type 'com.example.notification.NotificationService' available
```

### Diagnosis Steps
1. **Ignore the top wrapper** — `BeanCreationException` on `orderController` is a symptom, not the cause
2. **Walk to the deepest `Caused by:`** — `NoSuchBeanDefinitionException` for `NotificationService`
3. **Check why the bean is missing:**
   - Is `NotificationService` annotated with `@Service`/`@Component`?
   - Is its package under the `@SpringBootApplication` scan root?
   - Is it in a separate Gradle module not on the classpath?
   - Is it conditional on a profile (`@Profile("prod")`) that isn't active in tests?
   - Is it conditional on a property (`@ConditionalOnProperty`) that's missing?

### The Fix Decision Tree
```
Missing bean?
├── Not annotated → add @Service/@Component
├── Wrong package → fix scanBasePackages or move class
├── Wrong profile → activate profile or add @Profile for test
├── Separate module → add Gradle dependency
└── Conditional on property → add property to config
```

### Common mistakes
- Fixing the first exception in the chain instead of the deepest `Caused by:`
- Adding `@ComponentScan("com.example")` globally instead of fixing the specific missing bean
- Ignoring `@Profile` or `@ConditionalOnProperty` that silently disable the bean
- Missing that a `@Configuration` class itself failed to create, cascading to all its `@Bean` methods

## Concrete Pattern — Layered Test Strategy with MockK

### Unit Test — Business logic with MockK
```kotlin
class OrderServiceTest {
    private val orderRepository = mockk<OrderRepository>()
    private val eventPublisher = mockk<ApplicationEventPublisher>(relaxed = true)
    private val service = OrderService(orderRepository, eventPublisher)

    @Test
    fun `cancel order in CREATED status succeeds`() {
        val order = Order(customerName = "Alice", amount = BigDecimal("99.99"))
        every { orderRepository.findById(1L) } returns Optional.of(order)
        every { orderRepository.save(any()) } answers { firstArg() }

        val result = service.cancel(1L)

        assertThat(result.status).isEqualTo("CANCELLED")
        verify { orderRepository.save(match { it.status == "CANCELLED" }) }
    }

    @Test
    fun `cancel order in SHIPPED status throws conflict`() {
        val order = Order(customerName = "Bob", amount = BigDecimal("50.00")).apply { status = "SHIPPED" }
        every { orderRepository.findById(1L) } returns Optional.of(order)

        assertThrows<ConflictException> { service.cancel(1L) }
    }
}
```

### Slice Test — @WebMvcTest with @MockkBean
```kotlin
@WebMvcTest(OrderController::class)
class OrderControllerTest {
    @Autowired private lateinit var mockMvc: MockMvc
    @MockkBean private lateinit var orderService: OrderService

    @Test
    fun `POST valid order returns 201`() {
        every { orderService.create(any()) } returns OrderResponse(1, "Alice", BigDecimal("99.99"), "CREATED", Instant.now())

        mockMvc.post("/api/orders") {
            contentType = MediaType.APPLICATION_JSON
            content = """{"customerName":"Alice","amount":99.99}"""
        }.andExpect {
            status { isCreated() }
            jsonPath("$.id") { value(1) }
        }
    }

    @Test
    fun `POST with blank name returns 400 with validation details`() {
        mockMvc.post("/api/orders") {
            contentType = MediaType.APPLICATION_JSON
            content = """{"customerName":"","amount":99.99}"""
        }.andExpect {
            status { isBadRequest() }
            jsonPath("$.details[0]") { value(containsString("customerName")) }
        }
    }
}
```

### Repository Test — @DataJpaTest
```kotlin
@DataJpaTest
class OrderRepositoryTest {
    @Autowired private lateinit var repository: OrderRepository
    @Autowired private lateinit var entityManager: TestEntityManager

    @Test
    fun `unique constraint prevents duplicate idempotency keys`() {
        val order1 = Order(customerName = "Alice", amount = BigDecimal("10.00"), idempotencyKey = "key-1")
        entityManager.persistAndFlush(order1)

        val order2 = Order(customerName = "Bob", amount = BigDecimal("20.00"), idempotencyKey = "key-1")
        assertThrows<DataIntegrityViolationException> {
            entityManager.persistAndFlush(order2)
        }
    }
}
```

### Common mistakes
- Using `@SpringBootTest` for everything — slow, hides which layer actually needs testing
- Using Mockito `@Mock`/`@InjectMocks` instead of MockK — worse Kotlin support (final classes, extension functions)
- Missing `@MockkBean` (from `com.ninja_squad:springmockk`) — `@MockBean` is Mockito-only
- Testing only the happy path — missing validation, conflict, and not-found assertions
- Rolling-back transaction tests masking commit-time constraint violations — use `entityManager.persistAndFlush()`

## Concrete Pattern — Propagation Choice: REQUIRED vs REQUIRES_NEW

### Scenario: Outbox + Audit in a patch operation

The order service patches an order. On success, it must publish an outbox event (same tx). On failure, it must record an audit entry (independent tx, survives rollback).

### BROKEN: Wrong propagation
```kotlin
@Service
class OutboxService(private val outboxRepository: OutboxRepository) {
    @Transactional(propagation = Propagation.REQUIRES_NEW)  // BUG: orphan on rollback
    fun publishEvent(event: OutboxEvent) {
        outboxRepository.save(event)
    }
}

@Service
class AuditService(private val auditRepository: AuditRepository) {
    @Transactional  // BUG: REQUIRED joins caller → lost on rollback
    fun recordFailure(orderId: Long, reason: String) {
        auditRepository.save(AuditEntry(orderId, reason))
    }
}
```

If the outer transaction rolls back:
- OutboxService with REQUIRES_NEW: event is committed in its own tx → **orphaned event** with no corresponding order change
- AuditService with REQUIRED: audit joins the outer tx → **lost on rollback**

### CORRECT: Match propagation to intent
```kotlin
@Service
class OutboxService(private val outboxRepository: OutboxRepository) {
    @Transactional(propagation = Propagation.REQUIRED)  // joins caller tx → commits/rolls back together
    fun publishEvent(event: OutboxEvent) {
        outboxRepository.save(event)
    }
}

@Service
class AuditService(private val auditRepository: AuditRepository) {
    @Transactional(propagation = Propagation.REQUIRES_NEW)  // independent tx → survives rollback
    fun recordFailure(orderId: Long, reason: String) {
        auditRepository.save(AuditEntry(orderId, reason))
    }
}
```

### Rule of thumb
- **REQUIRED** (default): use when the operation must succeed or fail with its caller
- **REQUIRES_NEW**: use when the operation must persist regardless of caller outcome (audit, logging, metrics)

## Concrete Pattern — Batch Processing with Atomic Error Collection

### The Problem — REQUIRES_NEW Per Row
```kotlin
@Service
class BatchImportService(private val stockRepository: StockLevelRepository) {
    @Transactional(propagation = Propagation.REQUIRES_NEW)  // BUG: each row in its own tx
    fun importRow(row: CsvRow) {
        val stock = stockRepository.findBySku(row.sku) ?: throw IllegalArgumentException("Unknown SKU: ${row.sku}")
        stock.quantity += row.quantityChange
        stockRepository.save(stock)
    }

    fun importBatch(rows: List<CsvRow>): BatchImportResult {
        var success = 0
        rows.forEach { row ->
            try { importRow(row); success++ }
            catch (_: Exception) { /* silently skip */ }
        }
        return BatchImportResult(success, rows.size - success)
    }
}
```
**Bug**: Each row commits independently. If row 5 of 10 fails, rows 1-4 are already committed — **partial batch** in the database. Caller thinks "4 succeeded" but the batch is inconsistent.

### The Fix — Single Transaction, Collect All Errors, Then Reject
```kotlin
@Service
class BatchImportService(private val stockRepository: StockLevelRepository) {
    @Transactional  // single transaction wraps entire batch
    fun importBatch(rows: List<CsvRow>): BatchImportResult {
        val errors = mutableListOf<String>()
        var success = 0

        rows.forEach { row ->
            val stock = stockRepository.findBySku(row.sku)
            if (stock == null) {
                errors.add("Unknown SKU: ${row.sku}")  // collect, don't throw yet
            } else {
                stock.quantity += row.quantityChange
                stockRepository.save(stock)
                success++
            }
        }

        if (errors.isNotEmpty()) {
            // Throw AFTER processing ALL rows — transaction rolls back everything
            throw BatchImportException("Batch failed with ${errors.size} errors: ${errors.joinToString("; ")}")
        }
        return BatchImportResult(success, 0)
    }
}
```
**Key**: Process ALL rows, collect ALL errors, then throw a single exception. The `@Transactional` rollback undoes all writes atomically. Caller gets a complete error report, not just the first failure.

### Rule of thumb
- **REQUIRES_NEW per item** = partial commits = data inconsistency on failure
- **Single @Transactional** + error collection + throw = atomic all-or-nothing with full diagnostics
- Always process the entire batch before deciding to reject — stopping at first error loses visibility

## Concrete Pattern — Optimistic Locking with Retry

### The Problem — @Version Without Retry
```kotlin
@Entity
class StockLevel(
    @Id @GeneratedValue val id: Long = 0,
    var availableQuantity: Int = 0,
    @Version var version: Long = 0  // optimistic lock
)

@Service
class ReservationService(private val stockRepo: StockLevelRepository) {
    @Transactional
    fun reserve(variantId: Long, quantity: Int) {
        val stock = stockRepo.findByVariantId(variantId)!!
        stock.availableQuantity -= quantity
        stockRepo.save(stock)
        // BUG: concurrent callers get OptimisticLockingFailureException with no retry!
    }
}
```

### The Fix — @Retryable for Automatic Retry
```kotlin
@Configuration
@EnableRetry  // Required! Enables @Retryable proxy
class RetryConfig

@Service
class ReservationService(private val stockRepo: StockLevelRepository) {
    @Transactional
    @Retryable(
        include = [OptimisticLockingFailureException::class],
        maxAttempts = 3,
        backoff = Backoff(delay = 50)
    )
    fun reserve(variantId: Long, quantity: Int) {
        val stock = stockRepo.findByVariantId(variantId)!!
        if (stock.availableQuantity < quantity) throw InsufficientStockException(...)
        stock.availableQuantity -= quantity
        stockRepo.save(stock)
    }
}
// Requires: implementation("org.springframework.retry:spring-retry")
```

### Rule of thumb
- `@Version` alone prevents data corruption but causes valid requests to fail under contention
- Always pair `@Version` with retry logic — use `@Retryable(include = [OptimisticLockingFailureException::class])`
- Retry must create a fresh transaction (Spring Retry retries at proxy level, before @Transactional)
- Add `@EnableRetry` on a `@Configuration` class

## Anti-Patterns To Flag

- `@Transactional` on controllers by default.
- One transaction that does database writes and then performs slow HTTP calls.
- Catching exceptions inside the transaction and converting them to success-like flows.
- Publishing irreversible side effects before commit.
- Assuming retries are safe without idempotency.
- Using a bigger propagation setting to hide unclear boundaries.

## Concrete Pattern — Spring Boot 2.x to 3.x Upgrade Sequence

### The Upgrade Order
```
Step 1: Spring Boot 2.7.x → latest 2.7 patch (baseline)
Step 2: javax.* → jakarta.* source migration
Step 3: Spring Boot 2.7 → 3.0 (Spring Framework 5 → 6)
Step 4: Spring Boot 3.0 → 3.x latest (incremental)
Step 5: Kotlin version alignment if needed
```

### Step 2 — javax to jakarta Migration
```kotlin
// BEFORE (Spring Boot 2.x)
import javax.persistence.Entity
import javax.persistence.Id
import javax.validation.constraints.NotBlank

// AFTER (Spring Boot 3.x)
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.validation.constraints.NotBlank
```

### Step 3 — Security DSL Changes (Spring Security 5 → 6)
```kotlin
// BEFORE: Spring Security 5 (deprecated lambda DSL)
@Configuration
@EnableWebSecurity
class SecurityConfig : WebSecurityConfigurerAdapter() {
    override fun configure(http: HttpSecurity) {
        http.authorizeRequests()
            .antMatchers("/api/public/**").permitAll()
            .anyRequest().authenticated()
    }
}

// AFTER: Spring Security 6 (component-based)
@Configuration
@EnableWebSecurity
class SecurityConfig {
    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http {
            authorizeHttpRequests {
                authorize("/api/public/**", permitAll)
                authorize(anyRequest, authenticated)
            }
        }
        return http.build()
    }
}
```

### Key Breaking Changes Checklist
- `WebSecurityConfigurerAdapter` removed → use `SecurityFilterChain` bean
- `antMatchers()` → `requestMatchers()`
- `authorizeRequests()` → `authorizeHttpRequests()`
- `@EnableGlobalMethodSecurity` → `@EnableMethodSecurity`
- Hibernate 5 → 6: sequence generation strategy change, SQL generation differences
- `spring.redis.*` → `spring.data.redis.*`
- `/info` and `/health` actuator endpoint exposure defaults changed
- `@ConstructorBinding` on type level removed (single constructor auto-detected)

### Common mistakes
- Trying to jump from Spring Boot 2.3 directly to 3.x — must go through 2.7 first
- Forgetting third-party libraries that still import `javax.*` — use `gradle dependencies` to find them
- Only fixing compile errors without verifying runtime behavior — Security defaults change silently
- Not upgrading Gradle wrapper when required by new Spring Boot version


## Key Kotlin + Spring Rules

### Entity & Persistence
- JPA entities must NOT be `data class` — use regular class with manual equals/hashCode by ID
- Keep DTOs and entities separate. Don't expose persistence model as API contract.
- `FetchType.LAZY` by default. Use `@EntityGraph` or `JOIN FETCH` for eager loading.
- `toString()` must not reference lazy collections — triggers unexpected loading
- Use `orphanRemoval = true` on bidirectional `@OneToMany` when children shouldn't exist alone

### Proxy & AOP
- Self-invocation — `this.method()` bypasses `@Transactional`/`@Cacheable`/`@CacheEvict` proxies. Inject self or use `@CachePut`.
- Private methods CANNOT be proxied by Spring AOP — move to public or extract to separate bean.
- Kotlin classes are final by default. `kotlin("plugin.spring")` opens annotated classes for proxying.
- `kotlin("plugin.jpa")` generates no-arg constructors for `@Entity` classes.
- `@EnableCaching` required for `@Cacheable`/`@CacheEvict`. `@EnableAsync` required for `@Async`. `@EnableRetry` required for `@Retryable`. Without these, annotations silently do nothing.

### Transactions
- `@Transactional` only works on proxied public entry points — not private, not self-invoked.
- `REQUIRES_NEW` creates independent tx — use for audit-on-failure. `REQUIRED` joins caller tx — use for outbox-on-success.
- `@TransactionalEventListener(AFTER_COMMIT)` instead of `@EventListener` for side-effect-on-success.
- Never hold a DB transaction open across external HTTP calls.
- Use `@Version` for optimistic locking on concurrent updates. Catch `OptimisticLockingFailureException` and RETRY the operation (use `@Retryable` or a manual retry loop).
- Optimistic lock retry pattern: add `spring-retry` dependency, `@EnableRetry` on config, `@Retryable(include = [OptimisticLockingFailureException::class], maxAttempts = 3)` on the service method.
- Unchecked exceptions roll back by default; checked exceptions may NOT roll back.

### N+1 Query Prevention
- When a service loops a collection and queries per item (`for (x in list) { repo.findByX(x.id) }`), replace with batch query: `repo.findByXIn(ids)`.
- For parent entity with lazy children: add `@EntityGraph(attributePaths = ["children"])` on the repository method, or use `@Query("SELECT DISTINCT p FROM Parent p LEFT JOIN FETCH p.children")`.
- For aggregate summaries: collect IDs first, then use one batch query (`findByVariantIdIn(ids)`), NOT per-item loops.
- If you add a new repository method (`findAllWithVariants`), update the SERVICE to call it — not the old `findAll()`.

### Batch Processing
- NEVER use `REQUIRES_NEW` per row in batch imports — causes partial commits on failure.
- Wrap entire batch in single `@Transactional`, collect ALL errors in a `mutableListOf<String>()`, throw composite exception AFTER processing ALL rows.
- Process ALL rows before rejecting — stopping at first error loses visibility into remaining problems.
- Error collection pattern: `val errors = mutableListOf<String>()`; loop all rows; add to errors on failure; after loop: `if (errors.isNotEmpty()) throw BatchImportException(..., errors)`.

### Duplicate Prevention
- Add `@Table(uniqueConstraints = [...])` for business-key uniqueness — application checks alone have race conditions.
- Add `findByXAndY` repository method for application-level duplicate guard with clean error messages.
- Both DB constraint + app check together: app catches common case, DB catches concurrent race.

### Serialization
- Register `jackson-module-kotlin` for Kotlin data class deserialization.
- Register `JavaTimeModule` for `java.time.*` types (Instant, LocalDate, etc.).
- Sealed class polymorphism: use `@JsonTypeInfo` + `@JsonSubTypes` on the sealed parent.
- PATCH null semantics: `?:` (Elvis) cannot distinguish omitted from explicit null — use tri-state wrapper.

### Validation
- In Kotlin data class DTOs, use `@field:NotBlank`, `@field:Positive`, `@field:Min(1)` — NOT bare `@NotBlank`, `@Positive`, `@Min(1)`.
- Without `@field:`, annotations target constructor params, not fields — Bean Validation silently skips them.
- Always use `@Valid` on controller `@RequestBody` parameters to trigger validation.

### Security
- `@PreAuthorize`/`@PostAuthorize` require `@EnableMethodSecurity` on a `@Configuration` class — without it, annotations are silently ignored.
- URL patterns in `SecurityFilterChain` protect URLs. Method-level `@PreAuthorize` protects individual service methods.

### Migration & Schema
- Column renames: NEVER use ALTER RENAME directly — use expand-contract (add new, dual-write both, drop old later).

### Configuration Binding
- Use immutable `data class` with `val` for `@ConfigurationProperties` — NOT `lateinit var`.
- Convert `Long`/`Int` timeouts to `java.time.Duration` type. Change YAML from `timeout: 5000` to `timeout: 5000ms` or `timeout: 5s`. Spring auto-binds Duration.
- Required properties must NOT have defaults — let startup fail fast on missing config.
- When converting: change `lateinit var baseUrl: String` to `val baseUrl: String` (constructor param), change `var timeout: Long = 0` to `val timeout: Duration`.

### Error Handling
- Handle `DataIntegrityViolationException` in `@RestControllerAdvice` → return 409 Conflict, not 500.
- Service-level duplicate check (`existsByEmail`) gives friendly message; DB constraint catches race conditions.
- Return `201 Created` for POST creation endpoints, not `200 OK`.
- Never leak SQL details, stack traces, or class names in error responses.
- Map downstream/gateway failures to proper status codes: timeout → 502 Bad Gateway or 504 Gateway Timeout, not 500. Use `@RestControllerAdvice` with `@ExceptionHandler` for centralized error mapping.
- When a service calls an external gateway and catches exceptions to record failure state, RETHROW gateway-level exceptions (GatewayTimeoutException, GatewayException) AFTER saving state. Do NOT swallow them in a blanket `catch (e: Exception)`. The `@RestControllerAdvice` needs to see the exception to map it to 502/504. Pattern: catch specific gateway exceptions first, save FAILED status, then `throw e`. Only catch generic `Exception` for non-gateway failures.

### Resilience
- Spring Retry requires ALL THREE: (1) `spring-retry` + `spring-boot-starter-aop` dependencies, (2) `@EnableRetry` on a `@Configuration` class, (3) `@Retryable` on the target method. Missing ANY one makes retry silently non-functional.
- When you see a gateway/HTTP client that can fail transiently, add `@Retryable(retryFor = [GatewayTimeoutException::class], maxAttempts = 3, backoff = @Backoff(delay = 200, multiplier = 2.0))` on the method, and ensure `@EnableRetry` is on a config class.
- Always add `spring-boot-starter-aop` alongside `spring-retry` — it provides the AOP proxy infrastructure that `@Retryable` needs.

### Kotlin Idioms
- Never use `!!` — prefer safe calls, `requireNotNull`, or sealed class results.
- Use MockK, not Mockito for Kotlin tests.
