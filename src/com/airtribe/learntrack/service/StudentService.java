package com.airtribe.learntrack.service;

import java.util.List;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

public class StudentService {

	private StudentRepository repository = new StudentRepository();

	// With email
	public void addStudent(String firstName, String lastName, String email, String batch) {

		InputValidator.validateRequired("First Name", firstName);
		InputValidator.validateRequired("Batch", batch);
		InputValidator.validateEmail(email);
		int id = IdGenerator.getNextStudentId();
		Student student = new Student(id, firstName, lastName, email, batch, true);
		repository.add(student);
		System.out.println("Student added successfully: " + student);
	}

	// Without email (Method Overloading)
	public void addStudent(String firstName, String lastName, String batch) {

		InputValidator.validateRequired("First Name", firstName);
		InputValidator.validateRequired("Batch", batch);
		int id = IdGenerator.getNextStudentId();
		Student student = new Student(id, firstName, lastName, batch, true);
		repository.add(student);
		System.out.println("Student added successfully (no email): " + student);
	}

	// View All Students
	public List<Student> getAllStudents() {
		return repository.findAll();
	}

	// Find Student by ID
	public Student getStudentById(int id) throws EntityNotFoundException {

		InputValidator.validateId(id);
		Student student = repository.findById(id);
		if (student == null) {
			throw new EntityNotFoundException("Student not found with ID: " + id);
		}
		return student;
	}

	// Deactivate
	public void deactivateStudent(int id) throws EntityNotFoundException {

		Student student = getStudentById(id);
		student.setActive(false);
		System.out.println("Student deactivated successfully.");
	}
}