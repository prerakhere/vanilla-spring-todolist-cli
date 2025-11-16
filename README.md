# Spring Core To-Do List CLI

A simple command-line to-do list application built with pure Spring Core and Java. I built it with core spring to understand the foundational concepts of the Spring Framework without the added complexity of Spring MVC or Spring Boot.

## Core Concepts Covered

It was a good learning exercise to understand the following Spring fundamentals before moving on to higher abstractions of Spring ecosystem:

*   **Inversion of Control (IoC) Container**: The application is bootstrapped using `AnnotationConfigApplicationContext`, which acts as the Spring IoC container. It is responsible for instantiating, configuring, and assembling the application components (beans).
*   **Dependency Injection (DI)**: Dependencies between components (like `TaskService` needing a `TaskRepository`) are wired by the container through constructor injection. This makes the code decoupled and easier to test.
*   **Component Scanning**: The container discovers beans automatically using `@ComponentScan`. Classes annotated with `@Component`, `@Service`, and `@Repository` are detected and registered in the application context.
*   **Java-Based Configuration**: The application uses `@Configuration` classes to define the container's configuration, providing a modern, type-safe alternative to XML.
*   **Bean Lifecycle**: The `@PostConstruct` and `@PreDestroy` annotations are used to demonstrate how the container manages the lifecycle of beans, allowing for custom initialization and cleanup logic.
*   **Stereotype Annotations**: The use of `@Repository`, `@Service`, and `@Component` clearly defines the architectural layers of the application.

## Tech Stack

*   Java 21
*   Spring Framework 6.x (Core, Context)
*   Maven

## How to Run the Application

1.  **Prerequisites**:
    *   JDK 21 or later
    *   Apache Maven

2.  **Clone the repository**:
    ```
    git clone <your-repository-url>
    cd <your-repository-name>
    ```

3.  **Build the project**:
    ```
    mvn clean install
    ```

4.  **Run the application**:
    You can run the application directly from your IDE by executing the `main` method in the `Main` class.

    Alternatively, you can run it from the command line after building:
    ```
    mvn exec:java -Dexec.mainClass="org.example.Main"
    ```

## Available Commands

Once the application is running, you can use the following commands in the console:

*   `add <task description>`: Adds a new task to the list.
*   `list`: Displays all current tasks.
*   `done <task id>`: Marks a task as complete.
*   `delete <task id>`: Removes a task from the list.
*   `exit`: Shuts down the application.

