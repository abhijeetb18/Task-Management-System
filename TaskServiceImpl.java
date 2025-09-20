package com.example.taskmanagement.service;

import com.example.taskmanagement.dto.TaskRequest;
import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Override
    public List<Task> getTasksByFilters(Long statusId, Long assigneeId) 
    {
        return taskRepository.findByFilters(statusId, assigneeId);
    }

    @Override
    public Task createTask(TaskRequest taskRequest) 
    {
        return null;
    }

    @Override
    public Task updateTask(Long id, TaskRequest taskRequest) 
    {
        return null; 
    }

    @Override
    public void deleteTask(Long id) 
    {
        taskRepository.deleteById(id);
    }
}