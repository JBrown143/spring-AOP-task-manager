package com.example.taskmanager.controller;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.service.TaskService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.NoSuchElementException;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// Loads the Spring MVC testing environment
// specifically for TaskController.
@WebMvcTest(TaskController.class)
class TaskControllerTest {

    // Simulates HTTP requests to our controller.
    @Autowired
    private MockMvc mockMvc;

    // Replaces the real service with a mock.
    // No actual database connection is needed.
    @MockitoBean
    private TaskService taskService;

    private Task task;

    // Creates fresh sample data before each test.
    @BeforeEach
    void setUp() {

        task = new Task(
                1L,
                "Study Java",
                "Review Spring Boot",
                LocalDate.of(2026, 12, 20),
                false
        );
    }

    // TEST 1: Verify that a GET request
    // displays the pre-filled edit form.
    @Test
    void testShowEditForm() throws Exception {

        // Simulate the service finding task 1.
        when(taskService.getTaskById(1L))
                .thenReturn(task);

        mockMvc.perform(get("/tasks/1/edit"))

                // Verify HTTP status 200.
                .andExpect(status().isOk())

                // Verify the correct Thymeleaf view.
                .andExpect(view().name("task-form"))

                // Verify the model attributes.
                .andExpect(model().attribute("task", task))

                .andExpect(model().attribute(
                        "formTitle", "Edit Task"))

                .andExpect(model().attribute(
                        "formAction", "/tasks/1/edit"));

        // Verify that the controller called the service.
        verify(taskService).getTaskById(1L);
    }

    // TEST 2: Submit a valid edit form.
    @Test
    void testUpdateTask() throws Exception {

        when(taskService.getTaskById(1L))
                .thenReturn(task);

        // Simulate an HTML form submission.
        mockMvc.perform(post("/tasks/1/edit")

                        .param("title", "Study AWS")
                        .param("description", "Review EC2")
                        .param("dueDate", "2026-12-21")
                        .param("completed", "true"))

                // Verify HTTP status 302.
                .andExpect(status().isFound())

                // Verify the redirect destination.
                .andExpect(redirectedUrl("/tasks"))

                // Verify the success message.
                .andExpect(flash().attribute(
                        "successMessage",
                        "Task updated successfully!"));

        // Verify that the controller requested
        // an update through the service layer.
        verify(taskService)
                .updateTask(eq(1L), any(Task.class));
    }

    // TEST 3: Submit an invalid form
    // containing an empty task title.
    @Test
    void testUpdateTaskInvalidForm() throws Exception {

        when(taskService.getTaskById(1L))
                .thenReturn(task);

        mockMvc.perform(post("/tasks/1/edit")

                        .param("title", "")
                        .param("description", "Review EC2")
                        .param("dueDate", "2026-12-21")
                        .param("completed", "false"))

                .andExpect(status().isOk())

                // Return to the form instead of redirecting.
                .andExpect(view().name("task-form"))

                // Verify the title validation error.
                .andExpect(model().attributeHasFieldErrors(
                        "task", "title"));

        // Verify that invalid data was not saved.
        verify(taskService, never())
                .updateTask(anyLong(), any(Task.class));
    }

    // TEST 4: Request a nonexistent task.
    @Test
    void testTaskNotFound() throws Exception {

        // Simulate the service throwing an exception.
        when(taskService.getTaskById(999L))
                .thenThrow(new NoSuchElementException(
                        "Task with ID 999 was not found."));

        mockMvc.perform(get("/tasks/999/edit"))

                // Verify HTTP status 404.
                .andExpect(status().isNotFound())

                // Verify the correct error page.
                .andExpect(view().name("task-error"))

                // Verify the error message.
                .andExpect(model().attribute(
                        "errorMessage",
                        "Task with ID 999 was not found."));
    }
}