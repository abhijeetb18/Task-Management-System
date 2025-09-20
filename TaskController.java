package com.example.taskmanagement.controller;

import com.example.taskmanagement.dto.TaskRequest;
import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.service.TaskService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController 
{
    @Autowired
    private TaskService taskService;

    @GetMapping
    public List<Task> getTasks(@RequestParam(required = false) Long statusId,
                               @RequestParam(required = false) Long assigneeId) 
    {
        return taskService.getTasksByFilters(statusId, assigneeId);
    }

    @PostMapping
    public Task createTask(@RequestBody TaskRequest taskRequest) 
    {
        return taskService.createTask(taskRequest);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id,@RequestBody TaskRequest taskRequest) 
    {
        return taskService.updateTask(id, taskRequest);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Long id) 
    {
        taskService.deleteTask(id);
        return ResponseEntity.ok().build();
    }
    
}