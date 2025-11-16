package org.example.todo.repo;

import org.example.todo.domain.Task;
import java.util.List;
import java.util.Optional;

public interface TaskRepository {
    Task save(String title);
    Optional<Task> findById(long id);
    List<Task> findAll();
    boolean delete(long id);
}
