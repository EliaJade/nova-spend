package io.github.eliajade.nova_spend.enums;

import java.util.stream.Stream;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum Category {
	
	FOOD, TRANSPORT, RENT, ENTERTAINMENT, MISCELLANEOUS;

	
	/**
     * Converts a string from the AI into a valid Enum.
     * Handles: "food" -> FOOD, "  Transport  " -> TRANSPORT
     * Returns: MISCELLANEOUS if the AI sends something weird.
     * Uses JSONCREATOR
     */
	@JsonCreator
    public static Category fromAI(String value) {
        if (value == null || value.isBlank()) {
            return MISCELLANEOUS;
        }

        return Stream.of(Category.values())
                .filter(c -> c.name().equalsIgnoreCase(value.trim()))
                .findFirst()
                .orElse(MISCELLANEOUS);
    }
}


