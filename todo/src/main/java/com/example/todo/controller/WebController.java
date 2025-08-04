package com.example.todo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.todo.service.TodoService;

import org.springframework.ui.Model;

@Controller
public class WebController {
	@Autowired
	public TodoService service;
	
	@GetMapping("/view-tasks")
	public String viewTasks(Model model) {
		 model.addAttribute("todos",service.getAll());
		return "task-list";
		
	}

}
