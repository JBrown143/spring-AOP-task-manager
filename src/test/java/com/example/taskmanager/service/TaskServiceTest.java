package com.example.taskmanager.service;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.repository.TaskRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

// Enables Mockito support inside JUnit.
@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    // Creates a simulated repository.
    @Mock
    private TaskRepository taskRepository;

    // Creates a real TaskService and injects
    // our simulated repository into it.
    @InjectMocks
    private TaskService taskService;

    private Task task;

    // Creates fresh sample data before every test.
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

    // TEST 1: Retrieve all tasks.
    @Test
    void testGetAllTasks() {

        // Simulate the repository returning one task.
        when(taskRepository.findAll())
                .thenReturn(List.of(task));

        // Execute the actual service method.
        List<Task> results =
                taskService.getAllTasks("");

        // Verify the returned data.
        assertEquals(1, results.size());

        assertEquals("Study Java",
                results.get(0).getTitle());

        // Verify that the repository was called.
        verify(taskRepository).findAll();
    }

    // TEST 2: Search for a task by title.
    @Test
    void testSearchTasks() {

        when(taskRepository.findAll())
                .thenReturn(List.of(task));

        List<Task> results =
                taskService.getAllTasks("JAVA");

        // Verifies case-insensitive searching.
        assertEquals(1, results.size());

        assertEquals("Study Java",
                results.get(0).getTitle());
    }

    // TEST 3: Retrieve a task by ID.
    @Test
    void testGetTaskById() {

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(task));

        Task result = taskService.getTaskById(1L);

        assertEquals("Study Java",
                result.getTitle());

        verify(taskRepository).findById(1L);
    }

    // TEST 4: Create a new task.
    @Test
    void testAddTask() {

        taskService.addTask(task);

        // A new task should not have an existing ID.
        assertNull(task.getId());

        // Verify that the service saves the task.
        verify(taskRepository).save(task);
    }

    // TEST 5: Update an existing task.
    @Test
    void testUpdateTask() {

        Task updatedTask = new Task(
                null,
                "Study AWS",
                "Review EC2",
                LocalDate.of(2026, 12, 21),
                true
        );

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(task));

        taskService.updateTask(1L, updatedTask);

        // Verify that the fields were updated.
        assertEquals("Study AWS", task.getTitle());
        assertEquals("Review EC2", task.getDescription());

        assertEquals(LocalDate.of(2026, 12, 21),
                task.getDueDate());

        assertTrue(task.isCompleted());

        // Verify that the updated task was saved.
        verify(taskRepository).save(task);
    }

    // TEST 6: Attempt to update a nonexistent task.
    @Test
    void testUpdateTaskNotFound() {

        // Simulate the repository finding nothing.
        when(taskRepository.findById(999L))
                .thenReturn(Optional.empty());

        // Verify that the service throws an exception.
        assertThrows(NoSuchElementException.class,
                () -> taskService.updateTask(999L, task));

        // Verify that no task was saved.
        verify(taskRepository, never())
                .save(any(Task.class));
    }

    // TEST 7: Delete an existing task.
    @Test
    void testDeleteTask() {

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(task));

        taskService.deleteTask(1L);

        // Verify that the repository deletes the task.
        verify(taskRepository).delete(task);
    }
}