package com.example.taskmanagement.repository;

import com.example.taskmanagement.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long>, JpaSpecificationExecutor<Task> 
{
    List<Task> findByAssigneeId(Long assigneeId);
    
    List<Task> findByStatusId(Long statusId);
    
    @Query("SELECT t FROM Task t WHERE " +
           "(:statusId IS NULL OR t.status.id = :statusId) AND " +
           "(:assigneeId IS NULL OR t.assignee.id = :assigneeId)")
    List<Task> findByFilters(@Param("statusId") Long statusId, @Param("assigneeId") Long assigneeId);
}