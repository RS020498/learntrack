package com.airtribe.learntrack.service;

import java.util.List;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.enums.CourseStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

public class CourseService {

	private CourseRepository repository = new CourseRepository();

	// Add Course
	public void addCourse(String name, String description, int duration) {

		InputValidator.validateRequired("Course Name", name);
		InputValidator.validateRequired("Description", description);
		int id = IdGenerator.getNextCourseId();
		Course course = new Course(id, name, description, duration, true);
		repository.add(course);
		System.out.println("Course added successfully with ID: " + id);
	}

	// View All Courses
	public List<Course> getAllCourses() {
		return repository.findAll();
	}

	// Find Course by ID
	public Course getCourseById(int id) throws EntityNotFoundException {

		InputValidator.validateId(id);
		Course course = repository.findById(id);
		if (course == null) {
			throw new EntityNotFoundException("Course not found with ID: " + id);
		}
		return course;
	}

	// Activate OR Deactivate Course
	public void toggleCourseStatus(int id) throws EntityNotFoundException {

		Course course = getCourseById(id);
		course.setActive(!course.isActive());
		CourseStatus status = course.isActive() ? CourseStatus.ACTIVE : CourseStatus.INACTIVE;
		System.out.println("Course " + status + " successfully.");
	}
}