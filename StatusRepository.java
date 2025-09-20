package com.example.taskmanagement.repository;

import com.example.taskmanagement.model.EStatus;
import com.example.taskmanagement.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StatusRepository extends JpaRepository<Status, Long> 
{
    Optional<Status> findByName(EStatus name);
}