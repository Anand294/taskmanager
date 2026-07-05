package com.anand.taskmanagement.taskservices;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.anand.taskmanagement.task.Task;
import com.anand.taskmanagement.taskrepo.TaskRepo;

@Service
public class TaskService {
	
    @Autowired
    private  TaskRepo taskRepo;

    public Iterable<Task> getAllTasks() {
        return taskRepo.findAll();
    }
    public Optional<Task> getTaskById(Integer id){
    	return taskRepo.findById(id);
    }
    
    public Task addTask(Task task){
    	 if (task.getId() == null) {
    	        // New task
    	        task.setAddedTime(LocalDateTime.now());
    	    } else {
    	        // Existing task
    	        task.setUpdateTime(LocalDateTime.now());
    	    }
    	return taskRepo.save(task);
    }
}
