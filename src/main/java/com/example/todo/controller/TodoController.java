package com.example.todo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.todo.entity.Todo;
import com.example.todo.service.TodoService;

import jakarta.validation.Valid;

@Controller
public class TodoController {

	private final TodoService todoService;

	public TodoController(TodoService todoService) {
		this.todoService = todoService;
	}

	@GetMapping("/")
	public String index(Model model) {

		model.addAttribute("todos", todoService.findAll());
		model.addAttribute("todo", new Todo());
		return "index";
	}

	@PostMapping("/add")
	public String add(@Valid Todo todo, BindingResult bindingResult, Model model) {
		if (bindingResult.hasErrors()) {

			model.addAttribute("todos", todoService.findAll());
			return "index";
		}
		
		todoService.add(todo.getTitle());
		
		return "redirect:/";

	}

	@PostMapping("/delete/{id}")
	public String delete(@PathVariable long id) {
		todoService.delete(id);
		return "redirect:/";
	}

	@PostMapping("/toggle/{id}")
	public String toggle(@PathVariable long id) {
		todoService.toggle(id);
		return "redirect:/";
	}

	@GetMapping("/edit/{id}")
	public String editForm(@PathVariable Long id, Model model) {
		model.addAttribute("todo", todoService.findById(id));

		return "edit";
	}

	@PostMapping("/edit/{id}")
	public String edit(@PathVariable Long id, @RequestParam String title) {
		todoService.uppdate(id, title);
		return "redirect:/";
	}
	
	@GetMapping("/search")
	public String search(@RequestParam String keyword, Model model) {
		model.addAttribute("todos", todoService.search(keyword));
		model.addAttribute("todo", new Todo());
		model.addAttribute("keyword", keyword);
		
		return "index";
	}
	
	@GetMapping("/completed")
	public String completed(Model model) {
		model.addAttribute("todos", todoService.findByCompleted(true));
		
		model.addAttribute("todo", new Todo());
		
		return "index";
	}
	
	@GetMapping("/active")
	public String active(Model model) {
		model.addAttribute("todos", todoService.findByCompleted(false));
		
		model.addAttribute("todo", new Todo());
		
		return "index";
	}
}
