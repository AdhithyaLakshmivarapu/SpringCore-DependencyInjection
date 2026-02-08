# Spring Core DI & IoC
## _Same Business Logic. Three Configuration Styles._

Spring Core project demonstrating **Inversion of Control (IoC)** and **Dependency Injection (DI)** using the **same application logic** implemented with **three different Spring configuration approaches**.

This repository focuses on **understanding how Spring works internally**, not on building feature-heavy applications.

---

## What This Project Does

The application:
- Uses `LocalTime` to fetch the current system time
- Generates a greeting message (Morning / Afternoon / Evening)
- Injects dependencies using Spring’s IoC container

The **business logic is identical** in all implementations.  
Only the **bean configuration mechanism changes**.

---

## Configuration Approaches

This repository contains three implementations of the same project:

- **XML-based Configuration**
- **XML + Annotation-based Configuration**
- **100% Java-based Configuration (AppConfig)**

Each approach demonstrates a different way Spring manages beans and dependencies.

---

## Features Demonstrated

- Inversion of Control (IoC)
- Dependency Injection (Setter Injection)
- Bean wiring using different configuration styles
- Factory-method based bean creation
- Loose coupling using Spring Container

---

Each folder contains:
- Same package structure
- Same business classes
- Different Spring configuration style

---

## Configuration Details

### XML-Based Configuration
- Beans defined entirely in `applicationContext.xml`
- Dependencies injected using `<property>`
- Uses factory-method for `LocalTime`

### XML + Annotation Configuration
- XML used for component scanning
- Beans defined using `@Component`
- Dependencies injected using `@Autowired`

### Java-Based Configuration
- No XML configuration
- Beans defined using `@Configuration` and `@Bean`
- Type-safe and modern Spring approach

---

## Technologies Used

- Java
- Spring Core
- XML Configuration
- Annotation-based Configuration
- Java-based Configuration

---

## How to Run

1. Navigate to any configuration folder
2. Ensure Spring Core dependencies are available
3. Run the main class
4. Observe identical output across all approaches

---

## Sample Output
Good Morning Aditya

## Final Note

This repository is intentionally minimal.
The goal is to demonstrate **conceptual clarity of Spring Core**, not to inflate project complexity.
Understanding configuration styles is foundational before moving to Spring Boot.
