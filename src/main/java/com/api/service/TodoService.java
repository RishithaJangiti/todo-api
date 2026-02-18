package com.api.service;

import com.api.entity.Todo;
import com.api.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private final TodoRepository repo;

    public TodoService(TodoRepository repo) {
        this.repo = repo;
    }

    public Todo saveTodo(Todo todo) {
        return repo.save(todo);
    }

    public List<Todo> getAllTodos() {
        return repo.findAll();
    }

    public Todo getTodoById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));
    }

    public Todo updateTodo(int id, Todo todo) {

        Todo existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        existing.setTitle(todo.getTitle());
        existing.setDescription(todo.getDescription());
        existing.setStatus(todo.getStatus());

        return repo.save(existing);
    }

    public void deleteTodo(int id) {
        repo.deleteById(id);
    }
}
