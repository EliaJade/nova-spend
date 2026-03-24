package io.github.eliajade.nova_spend.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import io.github.eliajade.nova_spend.enums.Category;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Expense extends Base{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	// What the user actually typed (e.g., "Spent 20 on a burger")
    @Column(columnDefinition = "TEXT")
    private String rawInput;
    
    @Column(nullable = false)
	private String item;
	
    //What the ai filtered
	@Column(nullable = false)
	private String description;
	
	@Column(nullable = false)
	private BigDecimal amount;
	
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private Category category;
	
	// The date the ai calculates (e.g., last week)
    @Column(nullable = false)
    private LocalDateTime expenseDate;
}
