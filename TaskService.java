package com.example.taskmanagement.service;

import com.example.taskmanagement.dto.TaskRequest;
import com.example.taskmanagement.model.Task;
import java.util.List;

public interface TaskService 
{
    public List<Task> getTasksByFilters(Long statusId, Long assigneeId);
    
    public Task createTask(TaskRequest taskRequest);
    
    public Task updateTask(Long id, TaskRequest taskRequest);
    
    public void deleteTask(Long id);
}