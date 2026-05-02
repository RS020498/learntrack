package com.airtribe.learntrack.repository;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.entity.Student;

public class StudentRepository {

	private List<Student> studentList = new ArrayList<>();

	public void add(Student student) {
		studentList.add(student);
	}

	public List<Student> findAll() {
		return studentList;
	}

	public Student findById(int id) {
		for (Student s : studentList) {
			if (s.getId() == id) {
				return s;
			}
		}
		return null;
	}
}