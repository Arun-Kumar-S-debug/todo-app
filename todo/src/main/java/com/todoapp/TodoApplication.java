package com.todoapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication//Marks this class as the starting point of Spring Boot.
public class TodoApplication {
    public static void main(String[] args) {
        SpringApplication.run(TodoApplication.class, args);
    }
}


/*SpringApplication.run(...) → Tells Spring Boot to:

Start the embedded server (like Tomcat).

Initialize Spring context (all your beans like TodoController, TodoService, TodoRepository).

Make your application ready to handle requests. */