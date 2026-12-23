package com.taskmanager.task.service;

import com.taskmanager.task.entity.Task;

import java.util.List;
import java.util.Optional;

public interface TaskService {
    void addTask(Task task);
    void deleteTask(Integer userId);
    Optional<Task> getTaskById(Integer userId);
    List<Task> getAllTasks();
}
