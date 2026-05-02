=>Project Description
	* LearnTrack is a console-based Student & Course Management System built using Core Java.
	* It allows admins to:
		- Manage Students (add, view, search, deactivate).
		- Manage Courses (add, view, activate/deactivate).
		- Manage Enrollments (enroll students, view enrollments, update status).
	* The project focuses on Core Java concepts like:
		- OOP (Encapsulation, Inheritance, Polymorphism).
		- Collections (ArrayList).
		- Exception Handling.
		- Clean layered design (Entity, Repository, Service, UI).
		
=>Features
	* Student Management
		- Add new student (with/without email).
		- View all students
		- Search student by ID.
		- Deactivate student.
	* Course Management
		- Add new course.
		- View all courses.
		- Activate/Deactivate course.
	* Enrollment Management
		- Enroll student in a course.
		- View enrollments by student.
		- Update enrollment status (Completed / Cancelled).

=>Project Structure
	com.airtribe.learntrack
	│
	├── entity        → Data classes (Student, Course, Enrollment, Person)
	├── repository    → In-memory storage (ArrayList)
	├── service       → Business logic
	├── ui            → Main menu & user interaction
	├── util          → Helper classes (IdGenerator, InputValidator)
	├── exception     → Custom exceptions
	├── enums         → Fixed values (EnrollmentStatus, CourseStatus)
	
=>Technologies Used
	* Java 17 (LTS)
	* Core Java (OOP, Collections, Exception Handling)
	* Command Line (CLI-based UI)
		
=>How to Compile and Run.
	*Open Terminal/Command Prompt:
		- Navigate to the root directory of the project.
	* Compile: Run the following command to compile all files:
		javac -d bin src/com/airtribe/learntrack//*.java
	* Run: Execute the main class:
		java -cp bin com.airtribe.learntrack.ui.Main
	[You can also run using any IDE like IntelliJ or Eclipse.]
	
=>Class Diagram

	      +----------------+
          |    Person      |
          +----------------+
          | - id           |
          | - firstName    |
          | - lastName     |
          | - email        |
          +----------------+
                  ▲
                  |
          +----------------+
          |    Student     |
          +----------------+
          | - batch        |
          | - active       |
          +----------------+

+----------------+        +---------------------+
|    Course      |        |     Enrollment      |
+----------------+        +---------------------+
| - id           |        | - id                |
| - courseName   |        | - studentId         |
| - description  |        | - courseId          |
| - duration     |        | - enrollmentDate    |
| - active       |        | - status            |
+----------------+        +---------------------+