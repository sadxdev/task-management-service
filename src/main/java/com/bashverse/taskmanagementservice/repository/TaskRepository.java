package com.bashverse.taskmanagementservice.repository;

import com.bashverse.taskmanagementservice.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
