# Observability Spring Boot Starter

A reusable Spring Boot starter that provides distributed request tracing, correlation ID propagation, MDC logging, and Feign request interception across microservices.

---

## Features

* Automatic Correlation ID Generation
* Correlation ID Propagation Across Services
* MDC-Based Structured Logging
* Feign Client Interceptor
* Spring Boot Auto Configuration
* ELK Stack Integration
* Zero Configuration Integration
* Reusable Across Multiple Microservices

---

# Architecture

```text
Client
   |
   v
Auth Service
   |
   v
User Service
   |
   v
Order Service
   |
   v
Payment Service
```

Every request carries the same Correlation ID.

Example:

```text
X-Correlation-Id: 4e0a8c3f-bf62-48ef-aeb5-4dcda57e9d9f
```

---

# Problem Statement

In a distributed microservice architecture, a single request may travel through multiple services.

Example:

```text
Client
  |
  v
Auth Service
  |
  v
User Service
  |
  v
Order Service
```

Without request tracing, it becomes difficult to identify which logs belong to the same request.

This starter solves that problem by introducing Correlation IDs and automatic propagation.

---

# Components

## 1. CorrelationIdFilter

Responsible for:

* Reading incoming Correlation IDs
* Generating Correlation IDs when missing
* Storing Correlation IDs in MDC
* Adding Correlation IDs to response headers
* Cleaning MDC after request completion

### Request Flow

```text
Incoming Request
       |
       v
CorrelationIdFilter
       |
       v
MDC.put(correlation_id)
       |
       v
Application Logic
       |
       v
MDC.clear()
```

---

## 2. MDC Tracing

Stores request-scoped logging information.

Example:

```java
MDC.put("correlation_id", correlationId);
```

Every log automatically contains:

```json
{
  "correlation_id":"abc123"
}
```

when Logback MDC support is enabled.

---

## 3. Feign Interceptor

Automatically propagates Correlation IDs to downstream services.

Example:

```text
Auth Service
      |
      | X-Correlation-Id
      v
User Service
```

The same Correlation ID is preserved throughout the request lifecycle.

---

## 4. Spring Boot Auto Configuration

This starter automatically registers:

* CorrelationIdFilter
* Feign Request Interceptor

No manual bean registration is required.

---

# Project Structure

```text
observability-spring-boot-starter

src/main/java/com/koyta/observability

├── config
│   └── ObservabilityAutoConfiguration.java
│
├── constants
│   └── TraceConstants.java
│
├── filter
│   └── CorrelationIdFilter.java
│
├── interceptor
│   └── CorrelationFeignInterceptor.java
│
├── util
│   └── TraceUtils.java
│
└── resources
    └── META-INF
        └── spring
            └── org.springframework.boot.autoconfigure.AutoConfiguration.imports
```

---

# Auto Configuration

File:

```text
META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports
```

Content:

```text
com.koyta.observability.config.ObservabilityAutoConfiguration
```

Spring Boot automatically discovers and loads this configuration during application startup.

---

# Publishing

Published as a Maven artifact using GitHub Packages.

Artifact:

```xml
<dependency>
    <groupId>com.koyta</groupId>
    <artifactId>observability-spring-boot-starter</artifactId>
    <version>1.0.0</version>
</dependency>
```

---

# GitHub Package Repository

```xml
<repositories>
    <repository>
        <id>github</id>
        <url>
            https://maven.pkg.github.com/Abhishek6975/observability-spring-boot-starter
        </url>
    </repository>
</repositories>
```

---

# Usage Example

## Auth Service

Add dependency:

```xml
<dependency>
    <groupId>com.koyta</groupId>
    <artifactId>observability-spring-boot-starter</artifactId>
    <version>1.0.0</version>
</dependency>
```

No additional configuration required.

---

## Logback Configuration

```xml
<encoder class="net.logstash.logback.encoder.LogstashEncoder">
    <includeMdc>true</includeMdc>
</encoder>
```

---

# Example Logs

Auth Service

```json
{
  "service":"auth-service",
  "correlation_id":"abc123",
  "message":"User authenticated"
}
```

User Service

```json
{
  "service":"user-service",
  "correlation_id":"abc123",
  "message":"User profile fetched"
}
```

Order Service

```json
{
  "service":"order-service",
  "correlation_id":"abc123",
  "message":"Order created"
}
```

---

# ELK Integration

This starter works seamlessly with:

* Elasticsearch
* Logstash
* Kibana

Example Kibana Query:

```text
correlation_id : "abc123"
```

This allows complete end-to-end request tracing across services.

---

# Testing

Coverage includes:

* CorrelationIdFilter Tests
* Feign Interceptor Tests
* Auto Configuration Tests
* MDC Utility Tests
* Constants Validation Tests

Target:

```text
100% Line Coverage
100% Branch Coverage
```

---

# Future Enhancements

* OpenTelemetry Integration
* Zipkin Integration
* Jaeger Integration
* Distributed Metrics
* Request Latency Tracking
* Micrometer Support
* Spring Cloud Gateway Support

---

# Author

Abhishek Narkhede

Backend Engineer

Java | Spring Boot | Microservices | Kafka | ELK Stack | Distributed Systems
