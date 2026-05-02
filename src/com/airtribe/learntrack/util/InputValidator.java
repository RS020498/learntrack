package com.airtribe.learntrack.util;

import java.util.Scanner;

public class InputValidator {

	// ================= BASIC VALIDATIONS =================

	public static void validateRequired(String fieldName, String value) {
		if (value == null || value.trim().isEmpty()) {
			throw new IllegalArgumentException(fieldName + " is required");
		}
	}

	public static void validateEmail(String email) {
		if (email == null || email.trim().isEmpty()) {
			return; // optional
		}

		if (!email.contains("@") || !email.contains(".")) {
			throw new IllegalArgumentException("Invalid email format");
		}
	}

	public static void validateId(int id) {
		if (id <= 0) {
			throw new IllegalArgumentException("Invalid ID");
		}
	}

	// ================= INPUT METHODS =================

	// Read Integer within range
	public static int readIntInRange(Scanner scanner, String message, int min, int max) {
		while (true) {
			try {
				System.out.print(message);
				int value = Integer.parseInt(scanner.nextLine());
				if (value < min || value > max) {
					throw new IllegalArgumentException("Enter value between " + min + " and " + max);
				}
				return value;
			} catch (NumberFormatException e) {
				System.out.println("Invalid number. Please enter a valid integer.");
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	// Read Non-empty string
	public static String readNonEmptyString(Scanner scanner, String message) {
		while (true) {
			System.out.print(message);
			String input = scanner.nextLine();
			try {
				validateRequired("Field", input);
				return input;
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	// Read Valid Name (only letters)
	public static String readValidName(Scanner scanner, String message) {
		while (true) {
			System.out.print(message);
			String input = scanner.nextLine();
			try {
				validateRequired("Name", input);
				if (!input.matches("[a-zA-Z]+")) {
					throw new IllegalArgumentException("Name should contain only alphabets");
				}
				return input;
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	// Read Email (optional)
	public static String readValidEmail(Scanner scanner, String message) {
		while (true) {
			System.out.print(message);
			String input = scanner.nextLine();
			try {
				validateEmail(input);
				return input; // empty allowed
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
	}
}