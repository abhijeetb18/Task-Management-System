package com.example.taskmanagement.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Task 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
    private String title;

    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "status_id")
    private Status status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "priority_id")
    private Priority priority;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assignee_id")
    private User assignee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator_id")
    private User creator;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public Task() 
    {
    	
    }

    public Task(String title, String description, Status status, Priority priority, User assignee, User creator) 
    {
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.assignee = assignee;
        this.creator = creator;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    
    public Long getId() 
    { 
    	return id; 
    }
    
    public void setId(Long id) 
    { 
    	this.id = id; 
    }
    
    public String getTitle() 
    { 
    	return title; 
    }
    
    public void setTitle(String title) 
    { 
    	this.title = title; 
    }
    
    public String getDescription() 
    { 
    	return description; 
    }
    
    public void setDescription(String description) 
    { 
    	this.description = description; 
    }
    
    public Status getStatus() 
    { 
    	return status; 
    }
    
    public void setStatus(Status status) 
    { 
        this.status = status; 
        this.updatedAt = LocalDateTime.now();
    }
    
    public Priority getPriority() 
    { 
    	return priority; 
    }
    
    public void setPriority(Priority priority) 
    { 
        this.priority = priority; 
        this.updatedAt = LocalDateTime.now();
    }
    
    public User getAssignee() 
    { 
    	return assignee; 
    }
    
    public void setAssignee(User assignee) 
    { 
        this.assignee = assignee; 
        this.updatedAt = LocalDateTime.now();
    }
    
    public User getCreator() 
    { 
    	return creator; 
    }
    
    public void setCreator(User creator) 
    {
    	this.creator = creator; 
    }
    
    public LocalDateTime getCreatedAt() 
    { 
    	return createdAt; 
    }
    
    public void setCreatedAt(LocalDateTime createdAt) 
    { 
    	this.createdAt = createdAt; 
    }
    
    public LocalDateTime getUpdatedAt() 
    { 
    	return updatedAt; 
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) 
    { 
    	this.updatedAt = updatedAt; 
    }
}