package com.tka.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.entittes.Expense;
import com.tka.repositories.ExpenseRepository;

@Service
public class ExpenseService
{

	@Autowired
	private ExpenseRepository repo;

	public List<Expense> getAll()
	{
		return repo.findAll();
	}

	public Expense addExpense(Expense expense)
	{
		return repo.save(expense);
	}

	public void deleteExpense(Long id)
	{
		repo.deleteById(id);
	}
}
