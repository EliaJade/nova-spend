package io.github.eliajade.nova_spend.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.eliajade.nova_spend.entities.Expense;
import io.github.eliajade.nova_spend.services.ExpenseService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/expense")
@RequiredArgsConstructor
public class ExpenseController {

	private final ExpenseService expenseService;
	
	@PostMapping("/process")
	public ResponseEntity<Expense> processAndSaveExpense(@RequestBody String rawInput){
		return ResponseEntity.ok(expenseService.processAndSave(rawInput));
	}
	
}
