package com.airtribe.learntrack.repository;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.entity.Course;

public class CourseRepository {

	private List<Course> courseList = new ArrayList<>();

	public void add(Course course) {
		courseList.add(course);
	}

	public List<Course> findAll() {
		return courseList;
	}

	public Course findById(int id) {
		for (Course c : courseList) {
			if (c.getId() == id) {
				return c;
			}
		}
		return null;
	}
}