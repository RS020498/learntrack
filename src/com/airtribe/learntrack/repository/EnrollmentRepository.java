package com.airtribe.learntrack.repository;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.entity.Enrollment;

public class EnrollmentRepository {

	private List<Enrollment> enrollmentList = new ArrayList<>();

	public void add(Enrollment e) {
		enrollmentList.add(e);
	}

	public List<Enrollment> findAll() {
		return enrollmentList;
	}

	public Enrollment findById(int id) {
		for (Enrollment e : enrollmentList) {
			if (e.getId() == id)
				return e;
		}
		return null;
	}

	public List<Enrollment> findByStudentId(int studentId) {
		List<Enrollment> result = new ArrayList<>();
		for (Enrollment e : enrollmentList) {
			if (e.getStudentId() == studentId) {
				result.add(e);
			}
		}
		return result;
	}
}