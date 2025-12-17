# Custom Log Spring Boot Starter Project

This project serves as a comprehensive, hands-on learning experience that explores key Spring and Spring Boot internal mechanisms, including **Custom Annotations**, **Aspect-Oriented Programming (AOP)** via Proxies, the **Spring Bean Lifecycle** using `BeanPostProcessor`, and the implementation of a **Spring Boot Starter**.

The goal is to implement a simple yet powerful feature: automatically logging the start, end, and exceptions of any method within a service class annotated with `@CustomLog`.

## Project Structure

The project is structured as a Maven multi-module setup:

1.  **`custom-log-spring-boot-starter`**: The core library. It contains all the necessary logic for logging, proxy creation, and Spring Boot's Auto-Configuration.
2.  **`custom-log-demo`**: A separate Spring Boot application that consumes the `custom-log-spring-boot-starter` library to demonstrate its functionality.

## 🚀 Key Concepts and Lessons Learned

Developing this starter has been an incredible journey into the heart of the Spring Framework. Here are the main takeaways:

### 1. Mastering the Spring Bean Lifecycle with `BeanPostProcessor`

The secret to injecting custom logic (like logging) without modifying the original service class lies in the `BeanPostProcessor`.

* **`CustomLogBeanPostProcessor.java`**: This class intercepts the bean creation process **after initialization**.
* **AOP and Proxies**: If a bean (like `MyBusinessService`) is annotated with `@CustomLog`, the processor uses `ProxyFactory` to wrap the original bean, effectively creating a **Proxy** object. All subsequent calls go through this Proxy.
* **`MethodExecutionLogger.java`**: This is the **Advice (or `MethodInterceptor`)** responsible for the actual logging logic. It implements the core cross-cutting concern (logging) for AOP.

### 2. The Magic of Spring Boot Auto-Configuration (vs. Component Scan)

This project highlights a crucial distinction in Spring Boot development:

* **Auto-Configuration (`CustomLogAutoConfiguration`)**: For a Starter to work seamlessly, its components must be registered automatically.
* **The Power of `META-INF`**: Instead of relying on Component Scan (which typically scans the application's base package), we tell Spring Boot exactly where the Auto-Configuration class is by creating the file:
    `src/main/resources/META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports`
    This approach ensures that when the Starter JAR is added as a dependency, Spring Boot instantly finds and applies the configuration (e.g., registering the `CustomLogBeanPostProcessor`), providing the "just add the dependency and it works" Starter experience.

### 3. Creating and Testing a Spring Boot Starter

The multi-module structure simulates a real-world scenario where a library is consumed by an application.

* The `custom-log-demo` module depends on the `custom-log-spring-boot-starter`.
* The demo's `App.java` clearly shows the difference in execution between a service with `@CustomLog` (`MyBusinessService`) and one without (`UntouchedService`).

## ⚙️ How to Run the Project

1.  **Build and Install the Starter:**
    Navigate to the root directory of the project (`CustomLogProject`) and execute the Maven install command. This step is crucial, as it builds the Starter's JAR file and places it in your local Maven repository, making it available for the `custom-log-demo` module to consume.

    ```bash
    mvn clean install
    ```

2.  **Run the Demo Application:**
    Navigate to the `custom-log-demo` module directory and run the Spring Boot application.

    ```bash
    cd custom-log-demo
    # You can run it via Maven or your IDE (e.g., SpringApplication.run in App.java)
    mvn spring-boot:run 
    ```

## 🖥️ Expected Output

The `custom-log-demo` application runs three tests: a successful call, an error call on a logged service, and a call on an unlogged service. You will see the injected log output only for the service annotated with `@CustomLog`.

### Console Output:
<img width="1643" height="583" alt="image" src="https://github.com/user-attachments/assets/de478ea7-6622-4edd-9f8a-3463439e0c26" />
