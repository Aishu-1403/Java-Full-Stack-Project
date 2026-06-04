package com.tka.entittes;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity

public class Expense
{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String title;
	private Double amount;
	private String category;
	private LocalDate date;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	@Override
	public String toString() {
		return "Expense [id=" + id + ", title=" + title + ", amount=" + amount + ", category=" + category + ", date="
				+ date + "]";
	}
	public Expense(Long id, String title, Double amount, String category, LocalDate date) {
		super();
		this.id = id;
		this.title = title;
		this.amount = amount;
		this.category = category;
		this.date = date;
	}
	public Expense() {
		super();
		// TODO Auto-generated constructor stub
	}

	// getters & setters
}