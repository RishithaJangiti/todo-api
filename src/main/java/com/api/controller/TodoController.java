package com.api.controller;

import com.api.entity.Todo;
import com.api.service.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    @PostMapping
    public Todo addTodo(@RequestBody Todo todo) {
        return service.saveTodo(todo);
    }

    @GetMapping
    public List<Todo> getTodos() {
        return service.getAllTodos();
    }

    @GetMapping("/{id}")
    public Todo getTodo(@PathVariable int id) {
        return service.getTodoById(id);
    }

    @PutMapping("/{id}")
    public Todo updateTodo(@PathVariable int id, @RequestBody Todo todo) {
        return service.updateTodo(id, todo);
    }

    @DeleteMapping("/{id}")
    public String deleteTodo(@PathVariable int id) {
        service.deleteTodo(id);
        return "Todo deleted successfully";
    }
}
