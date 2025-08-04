 package com.example.todo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.todo.model.Todo;
@Service
public class TodoService {
	private List<Todo> todos=new ArrayList<>();
	private int idCounter=1;
	
	public List<Todo> getAll(){
		return todos;
	}
	public Todo getById(int id) {
		return todos.stream().filter(todo->todo.getId()==id).findFirst().orElse(null);
	}
	public Todo add(Todo todo) {
		todo.setId(idCounter++);
		todos.add(todo);
		return todo;
		
	}
	public Todo update(int id,Todo updatedTodo) {
		Todo existing=getById(id);
		if(existing!=null) {
			existing.setTask(updatedTodo.getTask());
			existing.setCompleted(updatedTodo.isCompleted());
		}
		
		
		return existing;
		
	}
	public boolean delete(int id) {
		return todos.removeIf(todo->todo.getId()==id);
		
	}

}
