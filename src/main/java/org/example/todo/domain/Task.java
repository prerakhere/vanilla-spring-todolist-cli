package org.example.todo.domain;

public class Task {
    private final long id;
    private final String title;
    private boolean done;

    public Task(long id, String title) {
        this.id = id;
        this.title = title;
    }
    public long getId() { return id; }
    public String getTitle() { return title; }
    public boolean isDone() { return done; }
    public void markDone() { this.done = true; }
}
