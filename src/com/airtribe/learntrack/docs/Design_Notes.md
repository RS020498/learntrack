=>Why I used ArrayList instead of Array
	* I used ArrayList instead of arrays because:
		- Size is dynamic (no need to define size in advance).
		- Easier to add/remove elements.
		- Provides built-in methods like: add(), get(), size().
	* In this project, data (students, courses, enrollments) keeps growing, so ArrayList is more suitable than 	fixed-size arrays.
	
=>Where I used static members and why
	==IdGenerator Class==
	WHERE:
	* I used static in the IdGenerator class:
		- private static int studentCounter = 1000;
	WHY:
	* To maintain a shared counter across the application.
	* Ensures unique IDs for: Students, Courses, Enrollments.
	* No need to create an object of IdGenerator.
	Benefit:
	* Simple and efficient way to generate unique IDs.
	
	==InputValidator Class==
	WHERE:
	* Methods like public static void validateEmail(String email)
	WHY:
	* These are utility methods that do not depend on the state of an object
	* They perform a specific task (validation) based only on the input provided.'
	BENEFIT:
	* You can call these methods directly using the class name (InputValidator.validateEmail(...)) from anywhere in the project, which makes the code more organized and easier to access.
	
=>Where I used inheritance and what I gained
	* I used inheritance here:
		Person (Parent Class)
				↑
		Student (Child Class)
		It establishes a "is-a" relationship (A Student is a Person).
	* Why?
		- Student shares common fields with Person:
			id
			firstName
			lastName
			email
	* What I gained:
		- Code reuse (no duplication of common fields).
		- Cleaner structure.
		- Easy to extend (can add Trainer later).
	
=>Layered Design
	* I followed a layered architecture in this project:
		- Entity Layer → Represents data (Student, Course, Enrollment).
		- Repository Layer → Handles data storage using ArrayList.
		- Service Layer → Contains business logic and validations.
		- UI Layer (Main class) → Handles user interaction and menu.
	*Benefits:
		- Clear separation of concerns.
		- Easier to maintain and debug.
		- Easy to extend (e.g., replace ArrayList with database later).