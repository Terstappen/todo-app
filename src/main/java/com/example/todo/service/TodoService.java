package com.example.todo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.todo.entity.Todo;
import com.example.todo.repository.TodoRepository;

@Service
public class TodoService {

	private final TodoRepository todoRepository;

	public TodoService(TodoRepository todoRepository) {
		this.todoRepository = todoRepository;
	}

	public List<Todo> findAll() {
		return todoRepository.findAll();
	}

	 public List<Todo> findByCompleted(boolean completed){
		 return todoRepository.findByCompleted(completed);
	 }
	
	public void add(String title) {
		Todo todo = new Todo();
		todo.setTitle(title);
		todo.setCreatedAt(LocalDateTime.now());
		todoRepository.save(todo);
	}

	public void delete(Long id) {
		todoRepository.deleteById(id);
	}

	public void toggle(Long id) {
		Todo todo = todoRepository.findById(id).orElse(null);

		if (todo != null) {
			todo.setCompleted(!todo.isCompleted());
			todoRepository.save(todo);
		}
	}

	public Todo findById(Long id) {
		return todoRepository.findById(id).orElse(null);
	}

	public void uppdate(Long id, String title) {
		Todo todo = todoRepository.findById(id).orElse(null);

		if (todo != null) {
			todo.setTitle(title);
			todoRepository.save(todo);
		}
	}
	
	public List<Todo> search(String keyword){
		return todoRepository.findByTitleContaining(keyword);
	}
}
