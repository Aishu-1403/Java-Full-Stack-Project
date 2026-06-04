package com.tka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ExpenseTarckerApplication
{

	public static void main(String[] args)
	{
		SpringApplication.run(ExpenseTarckerApplication.class, args);
		System.err.println("App started...");
	}

}
