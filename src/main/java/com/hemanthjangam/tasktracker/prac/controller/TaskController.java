package com.hemanthjangam.tasktracker.prac.controller;

import com.hemanthjangam.tasktracker.prac.dto.CreateTaskRequestDTO;
import com.hemanthjangam.tasktracker.prac.dto.UpdateTaskDTO;
import com.hemanthjangam.tasktracker.prac.entity.Status;
import com.hemanthjangam.tasktracker.prac.entity.Task;
import com.hemanthjangam.tasktracker.prac.service.TaskService;
import jakarta.annotation.Nullable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // getAllTasks
    @GetMapping("/")
    public ResponseEntity<List<Task>> getAllTasks(@RequestParam @Nullable Status status) {
        return ResponseEntity.ok(taskService.getAllTasks(status));
    }

    // getTask
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTask(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.getTask(id));
    }

    // createTask
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody CreateTaskRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.createTask(request));
    }

    // updateTask
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody UpdateTaskDTO request) {
        return ResponseEntity.ok().body(taskService.updateTask(request, id));
    }

    // deleteTask
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
