package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int studentIdCounter = 0;
    private static int courseIdCounter = 0;
    private static int enrollmentIdCounter = 0;

    public static synchronized int getNextStudentId() {
        return ++studentIdCounter;
    }

    public static synchronized int getNextCourseId() {
        return ++courseIdCounter;
    }

    public static synchronized int getNextEnrollmentId() {
        return ++enrollmentIdCounter;
    }

    private IdGenerator() {
    }
}

