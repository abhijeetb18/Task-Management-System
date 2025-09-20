package com.example.taskmanagement.model;

import jakarta.persistence.*;

@Entity
public class Priority 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 20)
    private EPriority name;

    public Priority() 
    {
    }

    public Priority(EPriority name) 
    {
        this.name = name;
    }

   
    public Long getId() 
    {
    	return id; 
    }
    
    public void setId(Long id) 
    { 
    	this.id = id; 
    }
    
    public EPriority getName() 
    { 
    	return name; 
    }
    
    public void setName(EPriority name) 
    { 
    	this.name = name; 
    }
    
}

