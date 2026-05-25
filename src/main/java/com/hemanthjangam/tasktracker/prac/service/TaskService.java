package com.hemanthjangam.tasktracker.prac.service;

import com.hemanthjangam.tasktracker.prac.dto.CreateTaskRequestDTO;
import com.hemanthjangam.tasktracker.prac.dto.UpdateTaskDTO;
import com.hemanthjangam.tasktracker.prac.entity.Status;
import com.hemanthjangam.tasktracker.prac.entity.Task;
import com.hemanthjangam.tasktracker.prac.exception.TaskNotFoundException;
import com.hemanthjangam.tasktracker.prac.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // create
    public Task createTask(CreateTaskRequestDTO request) {
        Task task = Task.builder()
                .description(request.getDescription())
                .status(request.getStatus())
                .createdAt(LocalDateTime.now())
                .build();

        task = taskRepository.save(task);

        return task;
    }

    // getAllTasks
    public List<Task> getAllTasks(Status status) {
        if (status != null) return taskRepository.findByStatus(status);
        return taskRepository.findAll();
    }

    // getTask
    public Task getTask(Long id) {
        return taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException("Task not found with the id " + id));
    }

    // update
    public Task updateTask(UpdateTaskDTO task, Long id) {
        Task updated = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with the id " + id));

        if (!task.getDescription().equals(updated.getDescription())) {
            updated.setUpdatedAt(LocalDateTime.now());
            updated.setDescription(task.getDescription());
        }

        if (!task.getStatus().equals(updated.getStatus())) {
            updated.setUpdatedAt(LocalDateTime.now());
            updated.setStatus(task.getStatus());
        }

        updated = taskRepository.save(updated);

        return updated;
    }

    // delete
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}
