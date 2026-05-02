package com.airtribe.learntrack.service;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.CourseStatus;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             StudentService studentService,
                             CourseService courseService) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public Enrollment enrollStudent(int studentId, int courseId) {
        InputValidator.validatePositive(studentId, "Student ID");
        InputValidator.validatePositive(courseId, "Course ID");

        Student student = studentService.findStudentById(studentId);
        if (!student.isActive()) {
            throw new InvalidInputException("Student is inactive with ID: " + studentId);
        }

        Course course = courseService.findCourseById(courseId);
        if (course.getStatus() != CourseStatus.ACTIVE) {
            throw new InvalidInputException("Course is inactive with ID: " + courseId);
        }

        boolean duplicateActiveEnrollment = enrollmentRepository.findByStudentId(studentId).stream()
                .anyMatch(enrollment -> enrollment.getCourseId() == courseId
                        && enrollment.getStatus() == EnrollmentStatus.ACTIVE);

        if (duplicateActiveEnrollment) {
            throw new InvalidInputException("Student is already actively enrolled in this course.");
        }

        String enrollmentDate = LocalDate.now()
                .format(DateTimeFormatter.ofPattern(AppConstants.DEFAULT_ENROLLMENT_DATE_FORMAT));

        Enrollment enrollment = new Enrollment(
                IdGenerator.getNextEnrollmentId(),
                studentId,
                courseId,
                enrollmentDate
        );
        enrollmentRepository.save(enrollment);
        return enrollment;
    }

    public List<Enrollment> getEnrollmentsByStudent(int studentId) {
        InputValidator.validatePositive(studentId, "Student ID");
        studentService.findStudentById(studentId);
        return enrollmentRepository.findByStudentId(studentId);
    }

    public void markCompleted(int enrollmentId) {
        Enrollment enrollment = findEnrollmentById(enrollmentId);
        enrollment.setStatus(EnrollmentStatus.COMPLETED);
    }

    public void cancelEnrollment(int enrollmentId) {
        Enrollment enrollment = findEnrollmentById(enrollmentId);
        enrollment.setStatus(EnrollmentStatus.CANCELLED);
    }

    public Enrollment findEnrollmentById(int id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(String.format(AppConstants.ENROLLMENT_NOT_FOUND, id)));
    }
}

