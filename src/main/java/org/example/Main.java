package org.example;

import org.example.todo.cli.ConsoleApp;
import org.example.todo.config.AppConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext ctx =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {
            ConsoleApp app = ctx.getBean(ConsoleApp.class);
            app.run();
        }
    }
}
