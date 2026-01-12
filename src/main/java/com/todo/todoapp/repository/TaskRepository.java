package com.todo.todoapp.repository;

import com.todo.todoapp.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // Καλύπτει το Search & Filtering Requirement
    List<Task> findByCategory(String category);
}