package com.tka.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tka.entittes.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
}