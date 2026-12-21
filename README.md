# Spring MVC Task Manager

## Project Overview

A web-based Task Manager application developed using Java,
Spring Boot, Spring MVC, and Thymeleaf. The application
allows users to create, view, update, search, and delete
tasks through a web browser.

## MVC Architecture

The Model layer is represented by the `Task.java` class
in the model package, which defines the ID, title,
description, due date, and completion status of each task.
The View layer consists of Thymeleaf HTML templates located
in the `src/main/resources/templates` directory, which
display task information and provide forms for user interaction.
The Controller layer is represented by `TaskController.java`,
which handles HTTP requests, communicates with the service
layer, and passes data to the appropriate views.
The `TaskService.java` class manages CRUD operations using
an in-memory ArrayList, maintaining a clear separation
between application logic, request handling, and presentation.

## Technologies Used

- Java 21
- Spring Boot 4.2.0
- Spring MVC
- Thymeleaf
- Maven
- HTML
- CSS
- IntelliJ IDEA

## Application Features

- Create new tasks.
- Display a list of all tasks.
- View individual task details.
- Edit existing tasks using pre-populated forms.
- Mark tasks as completed or pending.
- Delete tasks.
- Search tasks by title.
- Display one-time success messages after redirects.
- Handle nonexistent task IDs with a friendly error page.
- Validate required form fields.

## Project Structure

    src/main/
        java/com/example/taskmanager/
            controller/
                TaskController.java
            model/
                Task.java
            service/
                TaskService.java
            TaskmanagerApplication.java
        resources/
            static/
                style.css
            templates/
                task-list.html
                task-detail.html
                task-form.html
                task-error.html
            application.properties

## HTTP Request Mappings

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | /tasks | Display all tasks |
| GET | /tasks?search=Java | Search tasks by title |
| GET | /tasks/new | Display add task form |
| POST | /tasks | Create a new task |
| GET | /tasks/{id} | View task details |
| GET | /tasks/{id}/edit | Display edit form |
| POST | /tasks/{id}/edit | Update an existing task |
| POST | /tasks/{id}/delete | Delete an existing task |

## Spring MVC Concepts Demonstrated

- `@Controller` for handling web requests.
- `@GetMapping` and `@PostMapping` for HTTP request routing.
- `@ModelAttribute` for binding form data to Java objects.
- `@RequestParam` for retrieving search parameters.
- `@PathVariable` for retrieving task IDs from URLs.
- `RedirectAttributes` for displaying temporary success messages.
- `@ExceptionHandler` for graceful exception handling.
- Constructor dependency injection.
- Model-View-Controller separation of concerns.

## Running the Application

1. Open the project in IntelliJ IDEA.
2. Ensure Java 21 is installed and configured.
3. Allow Maven to resolve the project dependencies.
4. Open the IntelliJ terminal.
5. Run the following command:

       .\mvnw.cmd spring-boot:run

6. Open a web browser and navigate to:

       http://localhost:8080/tasks

## Data Storage

Tasks are stored in an in-memory ArrayList. Task data
is reset whenever the application is restarted.
A persistent database could be added in a future
version of the project.

## Future Improvements

- Integrate a persistent database.
- Add user authentication.
- Add task priority levels.
- Add overdue task notifications.
- Deploy the application to AWS.


---

## Assignment 2: Unit Testing a Spring Application

### Overview

This assignment extends the original Spring Boot
Task Manager application by introducing automated
testing with JUnit, Mockito, and MockMvc.

The application was also upgraded from ArrayList-based
storage to a relational H2 database using Spring Data
JPA and Hibernate.

### Technologies Used

- Java 21
- Spring Boot 4.2.0
- Spring MVC
- Spring Data JPA
- Hibernate
- H2 Database
- Thymeleaf
- Maven
- JUnit
- Mockito
- MockMvc
- Git and GitHub

### Application Architecture

Controller → Service → Repository → H2 Database

### Automated Test Suite

| Test Class | Tests | Purpose |
|---|---:|---|
| TaskUtilsTest | 5 | Overdue date logic, edge cases, and invalid inputs |
| TaskRepositoryTest | 3 | Custom JPA repository queries |
| TaskServiceTest | 7 | Business logic and mocked repository interactions |
| TaskControllerTest | 4 | HTTP requests, views, validation, and redirects |
| TaskmanagerApplicationTests | 1 | Spring application context |
| Total | 20 | All tests passing |

### Testing Concepts Demonstrated

- @Test
- @BeforeEach
- assertEquals
- assertTrue
- assertFalse
- assertThrows
- @DataJpaTest
- @Mock
- @InjectMocks
- @WebMvcTest
- @MockitoBean
- Mockito stubbing and verification
- MockMvc HTTP request simulation
- Independent test execution
- Exception handling
- Form validation

### Running the Automated Tests

Windows:

```powershell
.\mvnw.cmd clean test
```

Alternatively, with Maven installed:

```bash
mvn clean test
```

### Test Results

- Tests run: 20
- Failures: 0
- Errors: 0
- Skipped: 0
- Build status: BUILD SUCCESS

### Manual Functional Testing

The running application was also manually tested
to verify the following functionality:

- Create new tasks
- View task details
- Search for tasks
- Update existing tasks
- Mark tasks as completed
- Delete tasks

### Database Configuration

The application uses an H2 in-memory database.
Data is not retained after the application shuts down.

### Conclusion

This assignment demonstrates automated testing
across the utility, repository, service, and
controller layers of a Spring Boot application.

All 20 automated tests passed successfully.



### Automated Test Results Screenshot

The following screenshot demonstrates all 20
automated tests passing with zero failures,
zero errors, and zero skipped tests. 

C:\Users\jbrow\Downloads\taskmanager\screenshots\assignment 2 all 20 tests.jpg