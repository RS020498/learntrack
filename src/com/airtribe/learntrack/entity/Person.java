package com.airtribe.learntrack.entity;

public class Person {
	private int id;
	private String firstName;
	private String lastName;
	private String email;

	// Parameterized constructor
	public Person(int id, String firstName, String lastName, String email) {
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
	}

	// Chained constructor without email
	public Person(int id, String firstName, String lastName) {
		this(id, firstName, lastName, null);
	}

	// Display Name
	public String getDisplayName() {
		return firstName + " " + lastName;
	}

	// Required Getters
	public int getId() {
		return id;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getEmail() {
		return email;
	}

	// Required Setters
	public void setEmail(String email) {
		this.email = email;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

}
