package com.todo.todoapp.controller;

import com.todo.todoapp.entity.Task;
import com.todo.todoapp.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService; // Η μεταβλητή μας με μικρό t

    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks(); // Χρήση της μεταβλητής
    }

    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskService.saveTask(task);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }
}