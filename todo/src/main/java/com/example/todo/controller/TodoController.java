package com.example.todo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.todo.model.Todo;
import com.example.todo.service.TodoService;

@RestController
@RequestMapping("/todos")
public class TodoController {
	
	@Autowired
	public TodoService service;
	
	@GetMapping
	public List<Todo> getAll(){
		return service.getAll();
	}
	
	@GetMapping("/{id}")
	public Todo getById(@PathVariable int id) {
		return service.getById(id);
		
	}
	@PostMapping("/bulk")
	public List<Todo> addMultiple(@RequestBody List<Todo> todos ) {
		System.out.println("➡️ Received tasks: " + todos);
		List<Todo> addedTodos=new ArrayList<>();
		for(Todo todo:todos) {
			addedTodos.add(service.add(todo));
		}
		return addedTodos;
	}
	
	@PutMapping("/{id}")
	public Todo update(@PathVariable int id,@RequestBody Todo todo) {
		return service.update(id, todo);
		
	}
	
	@DeleteMapping("/{id}")
	public String delete(@PathVariable int id) {
		boolean deleted=service.delete(id);
		return deleted?"Deleted successfully":"Not found";
		
	}
}
