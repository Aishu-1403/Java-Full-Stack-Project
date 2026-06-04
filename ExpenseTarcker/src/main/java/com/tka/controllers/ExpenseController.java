package com.tka.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tka.entittes.Expense;
import com.tka.services.ExpenseService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/expenses")
public class ExpenseController
{

	@Autowired
	private ExpenseService service;

	@GetMapping
	public List<Expense> getAll()
	{
		return service.getAll();
	}

	@PostMapping
	public Expense add(@RequestBody Expense expense)
	{
		return service.addExpense(expense);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id)
	{
		service.deleteExpense(id);
		return "Deleted Successfully";
	}
}
