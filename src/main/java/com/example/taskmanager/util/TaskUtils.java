package com.example.taskmanager.util;

import java.time.LocalDate;

public class TaskUtils {

    // Determines whether a task is overdue.
    public static boolean isOverdue(
            LocalDate dueDate, LocalDate today) {

        // Validate the dates before performing
        // any comparisons.
        if (dueDate == null || today == null) {
            throw new IllegalArgumentException(
                    "Dates cannot be null");
        }

        // Returns true if the due date has passed.
        return dueDate.isBefore(today);
    }
}