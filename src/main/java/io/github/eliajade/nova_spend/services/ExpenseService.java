package io.github.eliajade.nova_spend.services;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import io.github.eliajade.nova_spend.ai.AiAgentService;
import io.github.eliajade.nova_spend.ai.ExpenseExtraction;
import io.github.eliajade.nova_spend.entities.Expense;
import io.github.eliajade.nova_spend.enums.Category;
import io.github.eliajade.nova_spend.mapper.ExpenseMapper;
import io.github.eliajade.nova_spend.repositories.ExpenseRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ExpenseService {

	private final ExpenseRepository expenseRepository;
	private final AiAgentService agentService;
	private final ExpenseMapper expenseMapper;
	
	public Expense processAndSave(String rawInput) {
		
		ExpenseExtraction details = agentService.extractDetails(rawInput);
		
		Expense expense = expenseMapper.toEntity(details);
		expense.setRawInput(rawInput);
		expenseRepository.save(expense);
        return expense;
    }
}
