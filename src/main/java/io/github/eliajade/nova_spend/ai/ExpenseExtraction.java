package io.github.eliajade.nova_spend.ai;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

public record ExpenseExtraction(
		BigDecimal amount,
	    String description,
	    String category,
	    String item,
	    Double confidence,
	    @JsonFormat(pattern = "yyyy-MM-dd")
	    LocalDate expenseDate,
	    String reasoning) {

}
