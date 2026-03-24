package io.github.eliajade.nova_spend.ai;

import java.time.LocalDate;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.eliajade.nova_spend.exceptions.UnintelligibleExpenseException;
import lombok.extern.slf4j.Slf4j;

/**
 * Service responsible for orchestrating AI-driven data extraction.
 * It transforms unstructured natural language strings into structured 
 * {@link ExpenseExtraction} objects using an LLM.
 */
@Service
@Slf4j
public class AiAgentService {
	
	
	private final ChatClient chatClient;
	private final BeanOutputConverter<ExpenseExtraction> converter;

	/**
	 * Constructs the service with required AI and JSON infrastructure.
	 * * @param builder The builder used to configure the ChatClient.
	 * @param objectMapper The system's global mapper, ensuring consistent date/time parsing.
	 */
	public AiAgentService(ChatClient.Builder builder, ObjectMapper objectMapper) {
		this.chatClient = builder.build();
		// Link the AI converter to the system's global date-aware mapper to prevent formatting errors
		this.converter = new BeanOutputConverter<>(ExpenseExtraction.class, objectMapper);
	}
	
	/**
	 * Parses a raw string input to identify expense details.
	 *
	 * @param rawInput The user's natural language input (e.g., "Spent 20 bucks on a burger today").
	 * @return A structured {@link ExpenseExtraction} record/class.
	 * @throws RuntimeException if the AI fails to return a valid schema match.
	 */
	public ExpenseExtraction extractDetails(String rawInput) {
		log.debug("Attempting to extract expense details from input: '{}'", rawInput);
		String currentDate = LocalDate.now().toString();
			ExpenseExtraction result = chatClient.prompt()
					.user(u -> u.text("""
			                Extract expense details from the provided input.
			                
			                Context:
							Today's date is {currentDate}.
			                
			                Rules:
			                1. CATEGORIES: CATEGORY: Assign the most logical category from this list:
							   - FOOD: Groceries, restaurants, snacks, drinks.
							   - TRANSPORT: Fuel, bus, train, Uber, car parts.
							   - RENT: Housing payments or utilities.
							   - ENTERTAINMENT: Movies, games, hobbies, electronics.
							   - MISCELLANEOUS: Anything else (e.g., furniture, lamps, clothes, pets).
							
							2. REJECTION: If the item is clearly NOT an expense or is nonsensical, set the category to 'UNKNOWN', amount to 0.0.
				            3. DATE CALCULATION: 
							   - DO NOT include timezone
						       - If no date is mentioned, use {currentDate}.
						       - If relative words are used (e.g., 'yesterday', 'last week', 'two days ago'), 
						         calculate the exact ISO date based on the CONTEXT ({currentDate}).
			                4. ITEM: Extract a short, 1-3 word name for the item or service purchased.
			                5. CONFIDENCE: Provide a decimal between 0.0 and 1.0. 
						       - 1.0 = You are certain of the amount, category, and date.
						       - 0.5 = You are guessing the category or the date is ambiguous.
						       - 0.2 = The input is gibberish or missing key info.
							6. REASONING: Always give the reason for sorting.	                
			                Input: "{input}"
			                """)//Explicit "ISO" Mention: Telling it to calculate the "exact ISO date" helps ensure you get 2026-03-23 instead of something like March 23rd
							
							.param("input", rawInput)
							.param("currentDate", currentDate))
					.call()
					// This converts the LLM's JSON string back into a Java Object
					.entity(this.converter);
			
			if ("UNKNOWN".equalsIgnoreCase(result.category()) || result.confidence() < 0.4) {
		        log.warn("AI could not categorize input: '{}'. Reasoning: {}", 
		                 rawInput, result.reasoning());
		        
		        // Throw a custom exception that your Controller can catch
		        throw new UnintelligibleExpenseException("I'm sorry, I couldn't figure out how to sort that expense. Could you try being more specific?");
		    }
			log.info("Successfully extracted expense: Category={}, Amount={}", 
					result.category(), result.amount());
			
			return result;
			
			
		
	}
	
}
