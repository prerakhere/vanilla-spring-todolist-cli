package org.example.todo.service;

import org.example.todo.domain.Task;
import org.example.todo.repo.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public Task add(String title) {
        return repo.save(title);
    }

    public List<Task> list() {
        return repo.findAll();
    }

    public boolean done(long id) {
        return repo.findById(id).map(t -> { t.markDone(); return true; }).orElse(false);
    }

    public boolean delete(long id) {
        return repo.delete(id);
    }
}
