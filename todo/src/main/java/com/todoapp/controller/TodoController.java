package com.todoapp.controller;

import com.todoapp.entity.Todo;
import com.todoapp.service.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController//Tells Spring that this class handles REST API requests and returns JSON data.
@RequestMapping("/todos")//All routes in this class will start with /todos (like /todos, /todos/{id}, etc.).
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    // ✅ returns all todos
    @GetMapping
    public List<Todo> getAllTodos() {
        return todoService.getAllTodos();
    }

    // ✅ returns only overdue todos
    @GetMapping("/overdue")
    public List<Todo> getOverDueTodos() {
        return todoService.getOverDueTodos();
    }

    @PostMapping
    public Todo addTodo(@RequestBody Todo todo) {
        return todoService.addTodo(todo);
    }

    @DeleteMapping("/{id}")
    public void deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
    }
}


//get curl:Invoke-RestMethod -Uri "http://localhost:8080/todos" -Method GET

/*post curl:Invoke-RestMethod -Uri "http://localhost:8080/todos" `
     -Method POST `
     -ContentType "application/json" `
     -Body '{"name":"Buy coffee","completed":false,"title":"learn","dueDate":"2025-10-26"}' */

//delete curl:Invoke-RestMethod -Uri "http://localhost:8080/todos/1" -Method DELETE

/*put curl:Invoke-RestMethod -Uri "http://localhost:8080/todos/3" `
  -Method PUT `
  -ContentType "application/json" `
  -Body '{"name":"Arun Kumar","title":"Learn Spring Boot Advanced","completed":true,"dueDate":"2025-10-30"}'
 */

//mvn clean package
//java -jar target/todo-0.0.1-SNAPSHOT.jar