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