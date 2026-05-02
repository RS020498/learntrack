package com.airtribe.learntrack.ui;

import java.util.List;
import java.util.Scanner;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.InputValidator;

public class Main {

	private static final StudentService studentService = new StudentService();
	private static final CourseService courseService = new CourseService();
	private static final EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);

	private static final Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {

		boolean exit = false;

		while (!exit) {
			printMainMenu();

			int choice = InputValidator.readIntInRange(scanner, "Select an option: ", 1, 4);

			switch (choice) {
			case 1 -> handleStudentMenu();
			case 2 -> handleCourseMenu();
			case 3 -> handleEnrollmentMenu();
			case 4 -> exit = true;
			}
		}

		System.out.println("Exiting LearnTrack. Goodbye!");
	}

	// ================= MAIN MENU =================
	private static void printMainMenu() {
		System.out.println("\n===== LearnTrack: Management System =====");
		System.out.println("1. Student Management");
		System.out.println("2. Course Management");
		System.out.println("3. Enrollment Management");
		System.out.println("4. Exit");
	}

	// ================= STUDENT MENU =================
	private static void handleStudentMenu() {

		boolean back = false;

		while (!back) {
			System.out.println("\n--- Student Management ---");
			System.out.println("1. Add New Student");
			System.out.println("2. View All Students");
			System.out.println("3. Search Student by ID");
			System.out.println("4. Deactivate a Student");
			System.out.println("5. Back to Main Menu");

			int choice = InputValidator.readIntInRange(scanner, "Option: ", 1, 5);

			switch (choice) {
			case 1 -> addStudentFlow();
			case 2 -> viewAllStudentsFlow();
			case 3 -> searchStudentFlow();
			case 4 -> deactivateStudentFlow();
			case 5 -> back = true;
			}
		}
	}

	// ================= COURSE MENU =================
	private static void handleCourseMenu() {

		boolean back = false;

		while (!back) {
			System.out.println("\n--- Course Management ---");
			System.out.println("1. Add New Course");
			System.out.println("2. View All Courses");
			System.out.println("3. Activate/Deactivate Course");
			System.out.println("4. Back to Main Menu");

			int choice = InputValidator.readIntInRange(scanner, "Option: ", 1, 4);

			switch (choice) {
			case 1 -> addCourseFlow();
			case 2 -> viewAllCoursesFlow();
			case 3 -> toggleCourseFlow();
			case 4 -> back = true;
			}
		}
	}

	// ================= ENROLLMENT MENU =================
	private static void handleEnrollmentMenu() {

		boolean back = false;

		while (!back) {
			System.out.println("\n--- Enrollment Management ---");
			System.out.println("1. Enroll Student");
			System.out.println("2. View Enrollments by Student");
			System.out.println("3. Update Enrollment Status");
			System.out.println("4. Back");

			int choice = InputValidator.readIntInRange(scanner, "Option: ", 1, 4);

			switch (choice) {
			case 1 -> enrollFlow();
			case 2 -> viewEnrollmentFlow();
			case 3 -> updateEnrollmentFlow();
			case 4 -> back = true;
			}
		}
	}

	// ================= STUDENT FLOWS =================
	private static void addStudentFlow() {
		try {
			String firstName = InputValidator.readValidName(scanner, "First Name: ");
			String lastName = InputValidator.readValidName(scanner, "Last Name: ");
			String batch = InputValidator.readNonEmptyString(scanner, "Batch: ");
			String email = InputValidator.readValidEmail(scanner, "Email (Press Enter to skip): ");

			if (email.isEmpty()) {
				studentService.addStudent(firstName, lastName, batch);
			} else {
				studentService.addStudent(firstName, lastName, email, batch);
			}

		} catch (IllegalArgumentException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

	private static void viewAllStudentsFlow() {
		List<Student> students = studentService.getAllStudents();

		if (students.isEmpty()) {
			System.out.println("No students found.");
			return;
		}

		System.out.println("\n--- Student List ---");
		for (Student s : students) {
			System.out.println(s);
		}
	}

	private static void searchStudentFlow() {
		try {
			int id = InputValidator.readIntInRange(scanner, "Enter ID to search: ", 1, 9999);
			Student student = studentService.getStudentById(id);
			System.out.println("Found: " + student);

		} catch (EntityNotFoundException e) {
			System.out.println(e.getMessage());
		} catch (IllegalArgumentException e) {
			System.out.println("Invalid input: " + e.getMessage());
		}
	}

	private static void deactivateStudentFlow() {
		try {
			int id = InputValidator.readIntInRange(scanner, "Enter ID to deactivate: ", 1, 9999);
			studentService.deactivateStudent(id);

		} catch (EntityNotFoundException e) {
			System.out.println(e.getMessage());
		}
	}

	// ================= COURSE FLOWS =================
	private static void addCourseFlow() {
		try {
			String name = InputValidator.readNonEmptyString(scanner, "Course Name: ");
			String desc = InputValidator.readNonEmptyString(scanner, "Description: ");
			int duration = InputValidator.readIntInRange(scanner, "Duration (weeks): ", 1, 52);
			courseService.addCourse(name, desc, duration);

		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
	}

	private static void viewAllCoursesFlow() {
		var courses = courseService.getAllCourses();

		if (courses.isEmpty()) {
			System.out.println("No courses found.");
			return;
		}

		System.out.println("\n--- Course List ---");
		for (var c : courses) {
			System.out.println("--------------------------------");
			System.out.println(c);
		}
	}

	private static void toggleCourseFlow() {
		try {
			int id = InputValidator.readIntInRange(scanner, "Enter Course ID: ", 1, 9999);
			courseService.toggleCourseStatus(id);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	// ================= ENROLLMENT FLOWS =================
	private static void enrollFlow() {
		try {
			int studentId = InputValidator.readIntInRange(scanner, "Student ID: ", 1, 9999);
			int courseId = InputValidator.readIntInRange(scanner, "Course ID: ", 1, 9999);
			enrollmentService.enrollStudent(studentId, courseId);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	private static void viewEnrollmentFlow() {
		try {
			int studentId = InputValidator.readIntInRange(scanner, "Student ID: ", 1, 9999);
			var list = enrollmentService.getEnrollmentsByStudent(studentId);
			if (list.isEmpty()) {
				System.out.println("No enrollments found.");
				return;
			}
			for (var e : list) {
				System.out.println("--------------------------------");
				System.out.println(e);
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	private static void updateEnrollmentFlow() {
		try {
			int id = InputValidator.readIntInRange(scanner, "Enrollment ID: ", 1, 9999);
			System.out.println("1. COMPLETE");
			System.out.println("2. CANCEL");
			int choice = InputValidator.readIntInRange(scanner, "Option: ", 1, 2);
			EnrollmentStatus status = (choice == 1) ? EnrollmentStatus.COMPLETED : EnrollmentStatus.CANCELLED;
			enrollmentService.updateEnrollmentStatus(id, status);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}