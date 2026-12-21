package com.example.taskmanager.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class TaskUtilsTest {

    // Shared variable for our tests.
    private LocalDate today;

    // Runs before every individual test method.
    @BeforeEach
    void setUp() {
        today = LocalDate.of(2026, 12, 20);
    }

    // TEST 1: Verify that a past due date
    // is considered overdue.
    @Test
    void testOverdueTask() {
        LocalDate dueDate = today.minusDays(1);

        assertTrue(TaskUtils.isOverdue(dueDate, today));
    }

    // TEST 2: Verify that a future due date
    // is not considered overdue.
    @Test
    void testFutureTask() {
        LocalDate dueDate = today.plusDays(1);

        assertFalse(TaskUtils.isOverdue(dueDate, today));
    }

    // TEST 3: Edge case.
    // A task due today is not overdue.
    @Test
    void testTaskDueToday() {
        assertEquals(false,
                TaskUtils.isOverdue(today, today));
    }

    // TEST 4: Verify that a null due date
    // throws an exception.
    @Test
    void testNullDueDate() {
        assertThrows(IllegalArgumentException.class,
                () -> TaskUtils.isOverdue(null, today));
    }

    // TEST 5: Verify that a null current date
    // also throws an exception.
    @Test
    void testNullCurrentDate() {
        assertThrows(IllegalArgumentException.class,
                () -> TaskUtils.isOverdue(today, null));
    }
}