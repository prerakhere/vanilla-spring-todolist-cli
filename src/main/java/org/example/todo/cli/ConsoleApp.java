package org.example.todo.cli;

import org.example.todo.domain.Task;
import org.example.todo.service.TaskService;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class ConsoleApp {
    private final TaskService service;

    public ConsoleApp(TaskService service) {
        this.service = service;
    }

    @PostConstruct
    public void init() {
        System.out.println("ConsoleApp initialized");
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("Shutting down, bye!");
    }

    public void run() {
        System.out.println("Commands: add <title> | list | done <id> | delete <id> | exit");
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("> ");
            String line = sc.nextLine().trim();
            if (line.equalsIgnoreCase("exit")) break;
            try {
                if (line.startsWith("add ")) {
                    var title = line.substring(4).trim();
                    var t = service.add(title);
                    System.out.println("Added #" + t.getId() + " " + t.getTitle());
                } else if (line.equals("list")) {
                    List<Task> all = service.list();
                    all.forEach(t -> System.out.printf("#%d [%s] %s%n", t.getId(), t.isDone() ? "x" : " ", t.getTitle()));
                } else if (line.startsWith("done ")) {
                    long id = Long.parseLong(line.substring(5).trim());
                    System.out.println(service.done(id) ? "Marked done" : "Not found");
                } else if (line.startsWith("delete ")) {
                    long id = Long.parseLong(line.substring(7).trim());
                    System.out.println(service.delete(id) ? "Deleted" : "Not found");
                } else {
                    System.out.println("Unknown command");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
