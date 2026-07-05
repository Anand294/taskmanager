package com.anand.taskmanagement.taskrepo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.anand.taskmanagement.task.Task;
@Repository
public interface TaskRepo extends JpaRepository<Task, Integer> {

}
