package io.github.eliajade.nova_spend.exceptions;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(UnintelligibleExpenseException.class)
    public ResponseEntity<?> handleAiParsingError(UnintelligibleExpenseException ex) {
        // We use your helper method here!
        return buildResponse(HttpStatus.UNPROCESSABLE_ENTITY, ex.getMessage());
    }
	
	// Handles the Date Parsing / JSON errors from Spring AI
    @ExceptionHandler({RuntimeException.class})
    public ResponseEntity<?> handleAllOtherErrors(Exception ex) {
        log.error("Global Catch: ", ex);
        return buildResponse(HttpStatus.BAD_REQUEST, "The AI returned a format I couldn't read. Please try again.");
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGeneralError(Exception ex) {
        // Catch-all for things like Database connection issues
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred.");
    }
	
	 private ResponseEntity<?> buildResponse(HttpStatus status, String message) {
	        return new ResponseEntity<>(Map.of(
	            "timestamp", LocalDateTime.now(), // Cuándo pasó
	            "status", status.value(),         // Código numérico (404, 500...)
	            "error", status.getReasonPhrase(),// Texto del error (Not Found...)
	            "message", message                // Tu mensaje personalizado del Service
	        ), status);
	    }
}
