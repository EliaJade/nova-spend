package io.github.eliajade.nova_spend.services;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import io.github.eliajade.nova_spend.entities.Expense;
import io.github.eliajade.nova_spend.enums.Category;
import io.github.eliajade.nova_spend.repositories.ExpenseRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ExpenseService {

	private final ExpenseRepository expenseRepository;
	
	public Expense processAndSave(String rawInput) {
        // 1. TODO: Call AI Agent here to extract details
        // For now, we "mock" it so you can test the database
        Expense expense = new Expense();
        expense.setRawInput(rawInput);
        expense.setDescription("Mock Description from AI");
        expense.setAmount(new BigDecimal("10.00"));
        expense.setCategory(Category.MISCELLANEOUS);
        expense.setExpenseDate(LocalDateTime.now());

        return expenseRepository.save(expense);
    }
}
