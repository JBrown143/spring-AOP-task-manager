package com.example.taskmanager.service;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;

// Tells Spring to create and manage this service.
@Service
public class TaskService {

    // The repository handles database operations.
    private final TaskRepository taskRepository;

    // Constructor dependency injection.
    // Spring supplies the repository when it
    // creates an instance of TaskService.
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // READ: Retrieve all tasks or search by title.
    public List<Task> getAllTasks(String search) {

        // Retrieve tasks from the database.
        List<Task> tasks = taskRepository.findAll();

        // If no search was provided, return all tasks.
        if (search == null || search.isBlank()) {
            return tasks;
        }

        List<Task> results = new ArrayList<>();

        // Convert the search term to lowercase
        // for case-insensitive searching.
        String query = search.trim()
                .toLowerCase(Locale.ROOT);

        for (Task task : tasks) {

            if (task.getTitle() != null &&
                    task.getTitle()
                            .toLowerCase(Locale.ROOT)
                            .contains(query)) {

                results.add(task);
            }
        }

        return results;
    }

    // READ: Retrieve an individual task by ID.
    public Task getTaskById(Long id) {

        // Search the database for the requested task.
        // Throw an exception if it does not exist.
        return taskRepository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Task with ID " + id
                                        + " was not found."));
    }

    // CREATE: Save a new task to the database.
    public void addTask(Task task) {

        // A new task must not have an existing ID.
        // The database will generate one automatically.
        task.setId(null);

        taskRepository.save(task);
    }

    // UPDATE: Modify an existing task.
    public void updateTask(Long id, Task updatedTask) {

        // Retrieve the original task.
        // Throws an exception if it does not exist.
        Task existingTask = getTaskById(id);

        // Replace the existing values.
        existingTask.setTitle(updatedTask.getTitle());

        existingTask.setDescription(
                updatedTask.getDescription());

        existingTask.setDueDate(
                updatedTask.getDueDate());

        existingTask.setCompleted(
                updatedTask.isCompleted());

        // Save the updated task to the database.
        taskRepository.save(existingTask);
    }

    // DELETE: Remove a task from the database.
    public void deleteTask(Long id) {

        // Verify that the task exists.
        Task task = getTaskById(id);

        // Delete the task from the database.
        taskRepository.delete(task);
    }
}