package org.example.todo.repo;

import org.example.todo.domain.Task;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryTaskRepository implements TaskRepository {
    private final Map<Long, Task> data = new LinkedHashMap<>();
    private final AtomicLong seq = new AtomicLong(0);

    @Override
    public Task save(String title) {
        long id = seq.incrementAndGet();
        Task t = new Task(id, title);
        data.put(id, t);
        return t;
    }

    @Override
    public Optional<Task> findById(long id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override
    public List<Task> findAll() {
        return new ArrayList<>(data.values());
    }

    @Override
    public boolean delete(long id) {
        return data.remove(id) != null;
    }
}
