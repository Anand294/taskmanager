package com.anand.taskmanagement.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.anand.taskmanagement.task.Task;
import com.anand.taskmanagement.taskservices.TaskService;

@RestController
public class Controller {
	
	@Autowired
    TaskService taskService;
	
	@GetMapping("/hello")
	public String hello(){
		return "hello";
	}
	
	@PostMapping("/add")
	public Task addTask(@RequestBody Task task) {
	 return taskService.addTask(task);	
	}
	@GetMapping("/task/{id}")
	public Optional<Task> getTask(@PathVariable Integer id) {
	 return taskService.getTaskById(id);	
	}
	@GetMapping("/task")
	public Iterable<Task> getAllTask() {
	 return taskService.getAllTasks();	
	}
	

}
