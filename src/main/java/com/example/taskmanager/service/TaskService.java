package com.example.taskmanager.service;

import com.example.taskmanager.model.Task;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;

// Tells Spring to create and manage this class.
@Service
public class TaskService {

    // Stores all of our Task objects in memory.
    private final List<Task> tasks = new ArrayList<>();

    // Keeps track of the next available task ID.
    private long nextId = 1;

    // READ: Retrieve all tasks or search by title.
    public List<Task> getAllTasks(String search) {

        List<Task> results = new ArrayList<>();

        String query = search.trim()
                .toLowerCase(Locale.ROOT);

        for (Task task : tasks) {

            if (task.getTitle()
                    .toLowerCase(Locale.ROOT)
                    .contains(query)) {

                results.add(task);
            }
        }

        return results;
    }

    // READ: Retrieve an individual task by ID.
    public Task getTaskById(Long id) {

        for (Task task : tasks) {

            if (task.getId().equals(id)) {
                return task;
            }
        }

        // If no matching task exists, throw an exception.
        throw new NoSuchElementException(
                "Task with ID " + id + " was not found."
        );
    }

    // CREATE: Add a new task to the ArrayList.
    public void addTask(Task task) {

        // Assign the task a unique ID.
        task.setId(nextId);

        // Increase the ID for the next task.
        nextId++;

        // Store the object in our ArrayList.
        tasks.add(task);
    }

    // UPDATE: Modify an existing task.
    public void updateTask(Long id, Task updatedTask) {

        // Find the original task.
        Task existingTask = getTaskById(id);

        // Replace its existing values with the new values.
        existingTask.setTitle(updatedTask.getTitle());

        existingTask.setDescription(
                updatedTask.getDescription()
        );

        existingTask.setDueDate(
                updatedTask.getDueDate()
        );

        existingTask.setCompleted(
                updatedTask.isCompleted()
        );
    }

    // DELETE: Remove a task from the ArrayList.
    public void deleteTask(Long id) {

        // Find the task that needs to be deleted.
        Task task = getTaskById(id);

        // Remove the object from the ArrayList.
        tasks.remove(task);
    }
}