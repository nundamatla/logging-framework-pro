# logging-framework

## Overview

`logging-framework` is a centralized, reusable logging framework built using Log4j2 for Java/Spring Boot applications.

It standardizes logging across microservices by providing:

- Structured JSON logging
- Trace ID propagation (`api-trace-id`)
- Environment-based logging
- Sensitive data masking
- Consistent logging APIs

---

## Features

- TRACE, DEBUG, INFO, WARN, ERROR, FATAL support
- JSON structured logs (console + rolling file)
- UTC timestamp format
- Automatic traceId generation and propagation
- Sensitive data masking (passwords, tokens, PII)
- Plug-and-play integration across microservices

---

## Log Format

```json
{
  "timestamp": "2026-04-01T02:15:41.042Z",
  "level": "INFO",
  "traceId": "7d8b5fe6-cf7b-4431-99ed-04c09b7e2016",
  "thread": "http-nio-8080-exec-1",
  "logger": "com.example.controller.UserController",
  "message": "User login successful for userId=12345"
}
```

---

## Trace ID (Correlation)

- Header: `api-trace-id`
- If not provided → generated automatically (UUID)
- Propagated to logs and response headers

---

## Masking Sensitive Data

Sensitive fields are automatically masked.

### String-based masking

```java
log.info("User login password=secret123 token=abc123");
```

Output:
```
User login password=**** token=****
```

### Structured masking

```java
Map<String, String> data = Map.of(
    "userId", "123",
    "password", "secret",
    "token", "abc123"
);

((LoggingServiceImpl) log).info("User login request", data);
```

---

## Environment-Based Logging

| Profile | Log Level |
|--------|----------|
| dev | DEBUG / TRACE |
| qa | INFO |
| stage | INFO |
| uat | INFO |
| prod | INFO |

---

## Integration (Microservices)

### Add Dependency

```xml
<dependency>
    <groupId>com.fis</groupId>
    <artifactId>logging-framework-pro</artifactId>
    <version>1.0.0</version>
</dependency>
```

### Enable Log4j2

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-log4j2</artifactId>
</dependency>
```

### Remove Default Logging

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
    <exclusions>
        <exclusion>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-logging</artifactId>
        </exclusion>
    </exclusions>
</dependency>
```

---

## Running the Application

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

---

## Usage

### Inject Logging Service

```java
@Autowired
private LoggingService log;
```

### Log Levels

```java
log.trace("Entering authentication flow for userId={}", userId);
log.debug("Fetched user details from DB for userId={}", userId);
log.info("User login successful for userId={}", userId);
log.warn("Login attempt with expired session for userId={}", userId);
log.error("Database failure while processing login", exception);
log.fatal("Critical system failure in authentication service", exception);
```

Note: FATAL is internally mapped to ERROR.

---

## Example API Logging Pattern

```java
log.info("API_REQUEST method={} path={} traceId={} userId={}",
        method, path, traceId, userId);

log.info("API_RESPONSE status={} path={} traceId={} durationMs={}",
        status, path, traceId, duration);

log.error("API_ERROR method={} path={} traceId={} errorCode={}",
        method, path, traceId, errorCode, exception);
```

---

## Log Output

- Console logs → stdout
- File logs → logs/app.log
- Rolling logs → time and size-based

---

## Best Practices

- Do not log sensitive data without masking
- Use INFO for business events, DEBUG for development
- Avoid string concatenation; use `{}` placeholders
- Always include contextual data (traceId, userId, requestId)
- Keep logs consistent across services

---

## Summary

`logging-framework` provides a standardized, secure, and traceable logging solution for microservices, improving observability and debugging.

---

