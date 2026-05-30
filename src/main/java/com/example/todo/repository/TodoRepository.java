package com.example.todo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.todo.entity.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> {
	
	List<Todo> findByTitleContaining(String keyword);
	
	List<Todo> findByCompleted(boolean completed);

}
