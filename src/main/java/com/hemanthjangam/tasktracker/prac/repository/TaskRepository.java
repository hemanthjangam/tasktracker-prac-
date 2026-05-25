package com.hemanthjangam.tasktracker.prac.repository;

import com.hemanthjangam.tasktracker.prac.entity.Status;
import com.hemanthjangam.tasktracker.prac.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus(Status status);
}
