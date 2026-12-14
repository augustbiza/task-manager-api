package com.augusto.taskmanager.service;

import com.augusto.taskmanager.model.Task;
import com.augusto.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) { this.taskRepository = taskRepository; }

    public Task createTask(String title, String description) {
        Task task = new Task(title, description);

        return taskRepository.save(task);
    }
}