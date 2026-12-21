package com.example.taskmanager.repository;

import com.example.taskmanager.model.Task;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// Loads the JPA repository and test database
// without starting the entire application.
@DataJpaTest
class TaskRepositoryTest {

    // Spring injects an actual repository.
    @Autowired
    private TaskRepository taskRepository;

    private LocalDate today;

    // Creates fresh sample data before every test.
    @BeforeEach
    void setUp() {

        today = LocalDate.of(2026, 12, 20);

        Task task1 = new Task(
                null,
                "Study Java",
                "Review JUnit",
                today.minusDays(1),
                false
        );

        Task task2 = new Task(
                null,
                "Study AWS",
                "Review EC2",
                today.plusDays(1),
                true
        );

        Task task3 = new Task(
                null,
                "Finish assignment",
                "Write repository tests",
                today,
                false
        );

        // Save our sample tasks to the test database.
        taskRepository.saveAll(
                List.of(task1, task2, task3));
    }

    // TEST 1: Retrieve incomplete tasks.
    @Test
    void testFindIncompleteTasks() {

        List<Task> tasks =
                taskRepository.findByCompleted(false);

        assertEquals(2, tasks.size());

        assertTrue(tasks.stream()
                .noneMatch(Task::isCompleted));
    }

    // TEST 2: Retrieve completed tasks.
    @Test
    void testFindCompletedTasks() {

        List<Task> tasks =
                taskRepository.findByCompleted(true);

        assertEquals(1, tasks.size());

        assertEquals("Study AWS",
                tasks.get(0).getTitle());

        assertTrue(tasks.get(0).isCompleted());
    }

    // TEST 3: Retrieve tasks whose due dates
    // occur before the specified date.
    @Test
    void testFindTasksDueBeforeToday() {

        List<Task> tasks =
                taskRepository.findByDueDateBefore(today);

        assertEquals(1, tasks.size());

        assertEquals("Study Java",
                tasks.get(0).getTitle());
    }
}