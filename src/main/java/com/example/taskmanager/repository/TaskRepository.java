package com.example.taskmanager.repository;

import com.example.taskmanager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

// JpaRepository provides built-in methods for
// saving, retrieving, updating and deleting tasks.
public interface TaskRepository
        extends JpaRepository<Task, Long> {

    // Custom query 1:
    // Retrieves tasks based on completion status.
    List<Task> findByCompleted(boolean completed);

    // Custom query 2:
    // Retrieves tasks with a due date before
    // the specified date.
    List<Task> findByDueDateBefore(LocalDate date);
}