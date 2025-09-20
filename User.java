package com.example.taskmanagement.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
public class User 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

 
    private String name;

    private String email;

    private String password;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id"))
    
    private Set<Role> roles = new HashSet<>();

    public User()//empty constructor
    {
    	
    }

    public User(String name, String email, String password) 
    {
        this.name = name;
        this.email = email;
        this.password = password;
        this.createdAt = LocalDateTime.now();
    }

   
    public Long getId() 
    {
    	return id; 
    }
    
    public void setId(Long id) 
    { 
    	this.id = id; 
    }
    
    public String getName() 
    { 
    	return name; 
    }
    
    public void setName(String name) 
    { 
    	this.name = name; 
    }
    
    public String getEmail() 
    { 
    	return email; 
    }
    
    public void setEmail(String email) 
    { 
    	this.email = email; 
    }
    
    public String getPassword() 
    { 
    	return password; 
    }
    
    public void setPassword(String password) 
    {
    	this.password = password; 
    }
    
    public LocalDateTime getCreatedAt() 
    { 
    	return createdAt; 
    }
    
    public void setCreatedAt(LocalDateTime createdAt) 
    { 
    	this.createdAt = createdAt; 
    }
    
    public Set<Role> getRoles() 
    { 
    	return roles; 
    }
    
    public void setRoles(Set<Role> roles) 
    {
    	this.roles = roles; 
    }
}