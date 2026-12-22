
# Spring AOP Task Manager

## Project Overview

A Java Spring Boot Task Manager application demonstrating
Aspect-Oriented Programming (AOP) through logging, performance
monitoring, and input validation.

This project extends an existing Spring MVC application by
implementing cross-cutting concerns independently of its
original business logic.

## Project Objectives

- Implement Aspect-Oriented Programming using Spring AOP.
- Separate cross-cutting concerns from business logic.
- Automatically log service method calls and results.
- Monitor repository method execution times.
- Validate incoming task IDs before service execution.
- Record exceptions and their messages.
- Verify functionality through automated integration testing.

## Technologies Used

- Java 21
- Spring Boot 4.2.0
- Spring MVC
- Spring AOP
- AspectJ
- Spring Data JPA
- Hibernate
- H2 Database
- Thymeleaf
- SLF4J
- Logback
- Maven
- JUnit
- Mockito
- MockMvc
- Git and GitHub
- IntelliJ IDEA

## Spring AOP Dependency

This project uses spring-boot-starter-aspectj, the Spring Boot 4
replacement for spring-boot-starter-aop specified in the
original assignment.

## What Is Aspect-Oriented Programming?

Aspect-Oriented Programming is a programming approach that
separates reusable supporting functionality from an
application's main business logic.

Logging, performance monitoring, and validation are examples
of cross-cutting concerns because they may be needed across
multiple application layers and methods.

AOP allows these concerns to be implemented independently
instead of repeating the same code throughout the application.

## AOP Concepts

### Aspect

An aspect is a class that contains functionality addressing
a cross-cutting concern.

Project example:
LoggingAspect handles service method logging independently
of TaskService.

### Join Point

A join point is a location during program execution where
additional behavior can be applied.

Project example:
The execution of TaskService.getTaskById() is a join point.

Spring AOP supports method-execution join points.

### Advice

Advice is the additional functionality executed when
a matching join point is intercepted.

Project example:
The logBefore() method records the name and arguments
of an intercepted service method.

### Pointcut

A pointcut is an expression that determines which
join points should be intercepted.

Project example:
The serviceMethods() pointcut identifies method executions
within the service layer.

### Weaving

Weaving connects aspects to the application code they target.

In this project, Spring uses runtime proxies to intercept
method calls and apply the appropriate advice without
rewriting the original service methods.

## AOP Advice Types

| Advice | Description | Project Application |
|---|---|---|
| @Before | Executes before a method | Logging and ID validation |
| @After | Executes after success or failure | Method completion logging |
| @AfterReturning | Executes after a successful return | Return value logging |
| @AfterThrowing | Executes when an exception propagates | Exception logging |
| @Around | Surrounds method execution | Repository performance monitoring |

## Application Architecture

```mermaid
flowchart TD
    A[Web Browser] --> B[TaskController]
    B --> C[Spring Service Proxy]
    C --> D[LoggingAspect]
    D --> E[ValidationAspect]
    E --> F{Valid Input?}
    F -->|Yes| G[TaskService]
    F -->|No| H[IllegalArgumentException]
    G --> I[Repository Proxy]
    I --> J[PerformanceAspect]
    J --> K[TaskRepository]
    K --> L[(H2 Database)]
    H --> M[Exception Logging]
```

## Project Structure

```text
src/main/java/com/example/taskmanager/
|
|-- aspect/
|   |-- AopPointcuts.java
|   |-- LoggingAspect.java
|   |-- PerformanceAspect.java
|   |-- ValidationAspect.java
|
|-- controller/
|   |-- TaskController.java
|
|-- model/
|   |-- Task.java
|
|-- repository/
|   |-- TaskRepository.java
|
|-- service/
|   |-- TaskService.java
|
|-- util/
|
|-- TaskmanagerApplication.java
```

## Implemented Aspects

### 1. LoggingAspect

The LoggingAspect intercepts service method calls and logs:

- Method names
- Method arguments
- Successful return values
- Exception types and messages
- Method completion

It implements @Before, @AfterReturning,
@AfterThrowing, and @After advice.

SLF4J provides the logging API, while Logback
provides the underlying logging implementation.

### 2. PerformanceAspect

The PerformanceAspect uses @Around advice to measure
repository method execution times.

System.nanoTime() records the starting and finishing times.

The elapsed time is converted into milliseconds and
recorded using SLF4J.

A finally block ensures that execution time is recorded
even when the intercepted operation throws an exception.

This demonstrates basic application performance
monitoring instrumentation.

### 3. ValidationAspect

The ValidationAspect uses @Before advice to validate
task IDs before service methods execute.

The following values are rejected:

- Null IDs
- Negative IDs
- Zero

Invalid IDs cause an IllegalArgumentException.

This prevents invalid requests from reaching the
original service method or its database operations.

## Aspect Ordering

LoggingAspect uses @Order(1).

ValidationAspect uses @Order(2).

Lower order values have higher precedence.

This allows the logging aspect to record incoming
requests and exceptions generated by the validation aspect.

## Reusable Pointcuts

All pointcut definitions are centralized in AopPointcuts.java.

| Pointcut | Responsibility |
|---|---|
| serviceMethods() | Targets service layer method executions |
| repositoryMethods() | Targets public TaskRepository methods |
| serviceMethodsWithId() | Targets service methods whose first declared parameter is Long |

Centralizing pointcuts reduces duplication and improves
maintainability.

## Example: Successful Execution

The following log entries were observed when retrieving
a task with a valid ID:

```text
[BEFORE] Method: getTaskById | Arguments: [1]
[VALIDATION] ID 1 passed validation.
[PERFORMANCE] Repository method: findById | Execution time: 33.9998 ms
[SUCCESS] Method: getTaskById | Return value: Task object
[AFTER] Method execution finished: getTaskById
```

The object representation has been shortened for readability.

## Example: Invalid Input

The following log entries demonstrate an invalid ID
being rejected before the service method executes:

```text
[BEFORE] Method: getTaskById | Arguments: [-5]
[VALIDATION] Invalid ID: -5 | Method: getTaskById
[ERROR] Method: getTaskById | Exception: IllegalArgumentException | Message: Task ID must be a positive number.
[AFTER] Method execution finished: getTaskById
```

The repository lookup does not execute for the rejected ID.

## Observed Repository Performance

| Repository Method | Observed Execution Time |
|---|---:|
| save() | 73.3 ms |
| findAll() | 11.0329 ms |
| findById() | 33.9998 ms |

These measurements represent individual local
observations rather than production performance benchmarks.

## Automated Testing

The project contains 25 automated tests.

| Test Category | Tests |
|---|---:|
| Utility tests | 5 |
| Repository tests | 3 |
| Service tests | 7 |
| Controller tests | 4 |
| Application context test | 1 |
| AOP integration tests | 5 |
| Total | 25 |

### AOP Integration Tests

The AOP integration tests verify:

1. Successful execution of logging, validation,
   and performance aspects.
2. Rejection of negative IDs.
3. Rejection of zero IDs.
4. Rejection of null IDs.
5. Exception logging when a positive ID does not exist.

Spring Boot's OutputCaptureExtension captures
console output for automated verification.

Transactional test rollback helps maintain test isolation.

### Final Test Results

```text
Tests run: 25
Failures: 0
Errors: 0
Skipped: 0

BUILD SUCCESS
```

## Regression Testing

Regression testing was performed throughout development
to verify that introducing new AOP functionality did not
break existing tested behavior.

All 20 original tests continued passing.

Five additional AOP integration tests were introduced,
bringing the final test suite to 25 passing tests.

## Running the Application

Requirements:

- Java 21
- Internet access for initial dependency resolution

Start the application on Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Open the following URL in a web browser:

http://localhost:8080/tasks

## Running Automated Tests

Run the complete test suite:

```powershell
.\mvnw.cmd clean test
```

Run only the AOP integration tests:

```powershell
.\mvnw.cmd "-Dtest=AopIntegrationTest" test
```

## Manual Verification

1. Start the Spring Boot application.
2. Create a new task.
3. Open the task details.
4. Examine the logging, validation, and performance output.
5. Navigate to http://localhost:8080/tasks/-5.
6. Observe the validation exception and error logs.

The application intentionally rejects invalid IDs.

## Cloud Engineering Relevance

This project demonstrates concepts applicable to
cloud-hosted enterprise applications:

- Application logging
- Performance monitoring
- Input validation
- Exception handling and investigation
- Observability
- Automated regression testing
- Application troubleshooting
- Separation of concerns

In a future AWS deployment, application logs could be
collected by Amazon CloudWatch Logs through a configured
logging pipeline for centralized monitoring and investigation.

## Current Limitations and Future Improvements

- H2 is used as a local development database.
- The application is not currently deployed to AWS.
- Invalid requests can produce a default Spring error page.
- Production implementations should redact sensitive
  method arguments and return values.
- Performance measurements are local and not load tested.
- Spring AOP interception requires calls through a proxy;
  internal self-invocation can bypass advice.
- Future improvements could include centralized exception
  handling, structured logging, CloudWatch integration,
  and deployment to Amazon EC2.

## Skills Demonstrated

- Aspect-Oriented Programming
- Spring Boot application development
- Java interfaces and abstraction
- Cross-cutting concerns
- Reusable pointcut expressions
- Logging and log analysis
- Performance instrumentation
- Exception handling
- Unit and integration testing
- Regression testing
- Technical documentation
- Version control
