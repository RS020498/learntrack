package com.airtribe.learntrack.service;

import java.time.LocalDate;
import java.util.List;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;

public class EnrollmentService {

	private EnrollmentRepository repository = new EnrollmentRepository();

	private StudentService studentService;
	private CourseService courseService;

	public EnrollmentService(StudentService studentService, CourseService courseService) {
		this.studentService = studentService;
		this.courseService = courseService;
	}

	// Enroll Student
	public void enrollStudent(int studentId, int courseId) throws EntityNotFoundException {

		Student student = studentService.getStudentById(studentId);
		Course course = courseService.getCourseById(courseId);

		if (!student.isActive()) {
			throw new IllegalArgumentException("Student is inactive");
		}

		if (!course.isActive()) {
			throw new IllegalArgumentException("Course is inactive");
		}

		int id = IdGenerator.getNextEnrollmentId();
		Enrollment enrollment = new Enrollment(id, studentId, courseId, LocalDate.now(), EnrollmentStatus.ACTIVE);
		repository.add(enrollment);
		System.out.println("Enrollment successful with ID: " + id);
	}

	// View by Student ID
	public List<Enrollment> getEnrollmentsByStudent(int studentId) throws EntityNotFoundException {

		studentService.getStudentById(studentId);
		return repository.findByStudentId(studentId);
	}

	// Update Status
	public void updateEnrollmentStatus(int enrollmentId, EnrollmentStatus status) throws EntityNotFoundException {

		Enrollment e = repository.findById(enrollmentId);
		if (e == null) {
			throw new EntityNotFoundException("Enrollment not found");
		}
		e.setStatus(status);
		System.out.println("Enrollment updated to " + status);
	}
}