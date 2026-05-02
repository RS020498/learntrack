package com.airtribe.learntrack.util;

/*
 Class to manage unique IDs.
 Use of static fields and methods.
 */
public class IdGenerator {

	private static int studentCounter = 1000;
	private static int courseCounter = 5000;
	private static int enrollmentCounter = 100;

	private IdGenerator() {
	}
	
	public static int getNextStudentId() {
        return ++studentCounter;
    }

    public static int getNextCourseId() {
        return ++courseCounter;
    }

    public static int getNextEnrollmentId() {
        return ++enrollmentCounter;
    }
}
