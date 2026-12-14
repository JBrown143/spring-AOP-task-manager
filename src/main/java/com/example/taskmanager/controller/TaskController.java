package com.example.taskmanager.controller;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.service.TaskService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.validation.BindingResult;
import org.springframework.http.HttpStatus;

import java.util.NoSuchElementException;

// Identifies this class as a Spring MVC controller.
@Controller

// All endpoints in this class begin with /tasks.
@RequestMapping("/tasks")
public class TaskController {

    // Gives the controller access to the service layer.
    private final TaskService taskService;

    // Constructor dependency injection.
    // Spring automatically provides the TaskService object.
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // ==========================================
    // READ: DISPLAY ALL TASKS
    // ==========================================

    @GetMapping
    public String listTasks(
            @RequestParam(name = "search",
                    defaultValue = "") String search,
            Model model) {

        // Retrieve tasks from the service.
        model.addAttribute(
                "tasks",
                taskService.getAllTasks(search)
        );

        // Preserve the user's search term.
        model.addAttribute("search", search);

        // Display task-list.html.
        return "task-list";
    }

    // ==========================================
    // READ: DISPLAY AN INDIVIDUAL TASK
    // ==========================================

    @GetMapping("/{id}")
    public String viewTask(
            @PathVariable("id") Long id,
            Model model) {

        // Find the requested task by its ID.
        Task task = taskService.getTaskById(id);

        // Make the object available to the HTML page.
        model.addAttribute("task", task);

        return "task-detail";
    }

    // ==========================================
    // CREATE: DISPLAY AN EMPTY FORM
    // ==========================================

    @GetMapping("/new")
    public String showAddForm(Model model) {

        // Give the form an empty Task object.
        model.addAttribute("task", new Task());

        // Set the heading and submission URL.
        model.addAttribute("formTitle", "Add Task");
        model.addAttribute("formAction", "/tasks");

        return "task-form";
    }

    // ==========================================
    // CREATE: PROCESS THE SUBMITTED FORM
    // ==========================================

    @PostMapping
    public String addTask(
            @ModelAttribute("task") Task task,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        // Validate the submitted form data.
        validateTask(task, result);

        // If there are errors, display the form again.
        if (result.hasErrors()) {

            model.addAttribute("formTitle", "Add Task");
            model.addAttribute("formAction", "/tasks");

            return "task-form";
        }

        // Ask the service to save the new task.
        taskService.addTask(task);

        // Create a one-time success message.
        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Task added successfully!"
        );

        // Redirect the browser to the task list.
        return "redirect:/tasks";
    }

    // ==========================================
    // UPDATE: DISPLAY A PRE-FILLED EDIT FORM
    // ==========================================

    @GetMapping("/{id}/edit")
    public String showEditForm(
            @PathVariable("id") Long id,
            Model model) {

        // Retrieve the task being edited.
        Task task = taskService.getTaskById(id);

        // Populate the form with its existing data.
        model.addAttribute("task", task);

        model.addAttribute("formTitle", "Edit Task");

        model.addAttribute(
                "formAction",
                "/tasks/" + id + "/edit"
        );

        return "task-form";
    }

    // ==========================================
    // UPDATE: PROCESS THE SUBMITTED EDIT FORM
    // ==========================================

    @PostMapping("/{id}/edit")
    public String updateTask(
            @PathVariable("id") Long id,
            @ModelAttribute("task") Task task,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        // Verify that the original task exists.
        taskService.getTaskById(id);

        // Validate the submitted information.
        validateTask(task, result);

        if (result.hasErrors()) {

            model.addAttribute("formTitle", "Edit Task");

            model.addAttribute(
                    "formAction",
                    "/tasks/" + id + "/edit"
            );

            return "task-form";
        }

        // Update the existing task using the new data.
        taskService.updateTask(id, task);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Task updated successfully!"
        );

        return "redirect:/tasks";
    }

    // ==========================================
    // DELETE: REMOVE AN EXISTING TASK
    // ==========================================

    @PostMapping("/{id}/delete")
    public String deleteTask(
            @PathVariable("id") Long id,
            RedirectAttributes redirectAttributes) {

        // Ask the service to delete the task.
        taskService.deleteTask(id);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Task deleted successfully!"
        );

        return "redirect:/tasks";
    }

    // ==========================================
    // VALIDATE THE FORM DATA
    // ==========================================

    private void validateTask(
            Task task,
            BindingResult result) {

        // Make sure the title is not empty.
        if (task.getTitle() == null
                || task.getTitle().isBlank()) {

            result.rejectValue(
                    "title",
                    "title.required",
                    "Please enter a task title."
            );
        }

        // Make sure a due date has been provided.
        if (!result.hasFieldErrors("dueDate")
                && task.getDueDate() == null) {

            result.rejectValue(
                    "dueDate",
                    "date.required",
                    "Please select a due date."
            );
        }
    }

    // ==========================================
    // HANDLE NONEXISTENT TASKS
    // ==========================================

    @ExceptionHandler(NoSuchElementException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleTaskNotFound(
            NoSuchElementException exception,
            Model model) {

        // Send the exception message to a friendly
        // HTML error page instead of a stack trace.
        model.addAttribute(
                "errorMessage",
                exception.getMessage()
        );

        return "task-error";
    }
}