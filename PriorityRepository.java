package com.example.taskmanagement.repository;

import com.example.taskmanagement.model.EPriority;
import com.example.taskmanagement.model.Priority;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PriorityRepository extends JpaRepository<Priority, Long> 
{
    Optional<Priority> findByName(EPriority name);
}