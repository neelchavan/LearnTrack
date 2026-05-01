package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        StudentRepository studentRepo = new StudentRepository();
        CourseRepository courseRepo = new CourseRepository();
        EnrollmentRepository enrollmentRepo = new EnrollmentRepository();

        StudentService studentService = new StudentService(studentRepo);
        CourseService courseService = new CourseService(courseRepo);
        EnrollmentService enrollmentService = new EnrollmentService(enrollmentRepo, studentService, courseService);

        try (Scanner scanner = new Scanner(System.in)) {
            runMainMenu(scanner, studentService, courseService, enrollmentService);
        }
    }

    private static void printHelloWorld(){
        System.out.println("Hello World");
    }

    private static void runMainMenu(Scanner scanner,
                                    StudentService studentService,
                                    CourseService courseService,
                                    EnrollmentService enrollmentService) {
        boolean running = true;

        while (running) {
            printMainMenu();
            Integer choice = readInt(scanner);
            if (choice == null) {
                continue;
            }

            switch (choice) {
                case MenuOptions.STUDENT_MANAGEMENT -> runStudentMenu(scanner, studentService);
                case MenuOptions.COURSE_MANAGEMENT -> runCourseMenu(scanner, courseService);
                case MenuOptions.ENROLLMENT_MANAGEMENT -> runEnrollmentMenu(scanner, enrollmentService);
                case MenuOptions.EXIT -> {
                    running = false;
                    System.out.println("Exiting " + AppConstants.APP_NAME + ". Goodbye!");
                }
                default -> System.out.println("Invalid choice. Please select a valid option.");
            }
        }
    }

    private static void runStudentMenu(Scanner scanner, StudentService studentService) {
        boolean back = false;

        while (!back) {
            printStudentMenu();
            Integer choice = readInt(scanner);
            if (choice == null) {
                continue;
            }

            switch (choice) {
                case MenuOptions.ADD_STUDENT -> handleAddStudent(scanner, studentService);
                case MenuOptions.VIEW_ALL_STUDENTS -> handleViewAllStudents(studentService);
                case MenuOptions.SEARCH_STUDENT_BY_ID -> handleSearchStudentById(scanner, studentService);
                case MenuOptions.UPDATE_STUDENT -> handleUpdateStudent(scanner, studentService);
                case MenuOptions.DEACTIVATE_STUDENT -> handleDeactivateStudent(scanner, studentService);
                case MenuOptions.BACK -> back = true;
                default -> System.out.println("Invalid choice. Please select a valid option.");
            }
        }
    }

    private static void runCourseMenu(Scanner scanner, CourseService courseService) {
        boolean back = false;

        while (!back) {
            printCourseMenu();
            Integer choice = readInt(scanner);
            if (choice == null) {
                continue;
            }

            switch (choice) {
                case MenuOptions.ADD_COURSE -> handleAddCourse(scanner, courseService);
                case MenuOptions.VIEW_ALL_COURSES -> handleViewAllCourses(courseService);
                case MenuOptions.SEARCH_COURSE_BY_ID -> handleSearchCourseById(scanner, courseService);
                case MenuOptions.UPDATE_COURSE -> handleUpdateCourse(scanner, courseService);
                case MenuOptions.TOGGLE_COURSE_STATUS -> handleToggleCourseStatus(scanner, courseService);
                case MenuOptions.BACK -> back = true;
                default -> System.out.println("Invalid choice. Please select a valid option.");
            }
        }
    }

    private static void runEnrollmentMenu(Scanner scanner, EnrollmentService enrollmentService) {
        boolean back = false;

        while (!back) {
            printEnrollmentMenu();
            Integer choice = readInt(scanner);
            if (choice == null) {
                continue;
            }

            switch (choice) {
                case MenuOptions.ENROLL_STUDENT -> handleEnrollStudent(scanner, enrollmentService);
                case MenuOptions.VIEW_ENROLLMENTS_BY_STUDENT -> handleViewEnrollmentsByStudent(scanner, enrollmentService);
                case MenuOptions.MARK_ENROLLMENT_COMPLETED -> handleMarkEnrollmentCompleted(scanner, enrollmentService);
                case MenuOptions.CANCEL_ENROLLMENT -> handleCancelEnrollment(scanner, enrollmentService);
                case MenuOptions.BACK -> back = true;
                default -> System.out.println("Invalid choice. Please select a valid option.");
            }
        }
    }

    private static void handleAddStudent(Scanner scanner, StudentService studentService) {
        System.out.print("First Name: ");
        String firstName = scanner.nextLine().trim();
        System.out.print("Last Name: ");
        String lastName = scanner.nextLine().trim();
        System.out.print("Email (press Enter to skip): ");
        String email = scanner.nextLine().trim();
        System.out.print("Batch: ");
        String batch = scanner.nextLine().trim();

        try {
            Student student = email.isEmpty()
                    ? studentService.addStudent(firstName, lastName, batch)
                    : studentService.addStudent(firstName, lastName, email, batch);
            System.out.println("Student added: " + student);
        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleViewAllStudents(StudentService studentService) {
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }
        students.forEach(System.out::println);
    }

    private static void handleSearchStudentById(Scanner scanner, StudentService studentService) {
        System.out.print("Enter Student ID: ");
        Integer id = readInt(scanner);
        if (id == null) {
            return;
        }

        try {
            System.out.println(studentService.findStudentById(id));
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleUpdateStudent(Scanner scanner, StudentService studentService) {
        System.out.print("Enter Student ID: ");
        Integer id = readInt(scanner);
        if (id == null) {
            return;
        }

        System.out.println("Choose update type:");
        System.out.println("1. Update Email");
        System.out.println("2. Update Batch");
        System.out.print("Enter choice: ");
        Integer updateChoice = readInt(scanner);
        if (updateChoice == null) {
            return;
        }

        try {
            if (updateChoice == 1) {
                System.out.print("Enter new email: ");
                String email = scanner.nextLine().trim();
                studentService.updateStudentEmail(id, email);
                System.out.println("Student email updated.");
            } else if (updateChoice == 2) {
                System.out.print("Enter new batch: ");
                String batch = scanner.nextLine().trim();
                studentService.updateStudentBatch(id, batch);
                System.out.println("Student batch updated.");
            } else {
                System.out.println("Invalid update choice.");
            }
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleDeactivateStudent(Scanner scanner, StudentService studentService) {
        System.out.print("Enter Student ID: ");
        Integer id = readInt(scanner);
        if (id == null) {
            return;
        }

        try {
            studentService.deactivateStudent(id);
            System.out.println("Student deactivated.");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleAddCourse(Scanner scanner, CourseService courseService) {
        System.out.print("Course Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Description: ");
        String description = scanner.nextLine().trim();
        System.out.print("Duration in weeks: ");
        Integer duration = readInt(scanner);
        if (duration == null) {
            return;
        }

        try {
            Course course = courseService.addCourse(name, description, duration);
            System.out.println("Course added: " + course);
        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleViewAllCourses(CourseService courseService) {
        List<Course> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        courses.forEach(System.out::println);
    }

    private static void handleSearchCourseById(Scanner scanner, CourseService courseService) {
        System.out.print("Enter Course ID: ");
        Integer id = readInt(scanner);
        if (id == null) {
            return;
        }

        try {
            System.out.println(courseService.findCourseById(id));
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleUpdateCourse(Scanner scanner, CourseService courseService) {
        System.out.print("Enter Course ID: ");
        Integer id = readInt(scanner);
        if (id == null) {
            return;
        }

        System.out.print("New Course Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("New Description: ");
        String description = scanner.nextLine().trim();
        System.out.print("New Duration in weeks: ");
        Integer duration = readInt(scanner);
        if (duration == null) {
            return;
        }

        try {
            courseService.updateCourse(id, name, description, duration);
            System.out.println("Course updated.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleToggleCourseStatus(Scanner scanner, CourseService courseService) {
        System.out.print("Enter Course ID: ");
        Integer id = readInt(scanner);
        if (id == null) {
            return;
        }

        try {
            courseService.toggleCourseStatus(id);
            System.out.println("Course status toggled.");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleEnrollStudent(Scanner scanner, EnrollmentService enrollmentService) {
        System.out.print("Enter Student ID: ");
        Integer studentId = readInt(scanner);
        if (studentId == null) {
            return;
        }

        System.out.print("Enter Course ID: ");
        Integer courseId = readInt(scanner);
        if (courseId == null) {
            return;
        }

        try {
            Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
            System.out.println("Enrollment created: " + enrollment);
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleViewEnrollmentsByStudent(Scanner scanner, EnrollmentService enrollmentService) {
        System.out.print("Enter Student ID: ");
        Integer studentId = readInt(scanner);
        if (studentId == null) {
            return;
        }

        try {
            List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
            if (enrollments.isEmpty()) {
                System.out.println("No enrollments found for this student.");
                return;
            }
            enrollments.forEach(System.out::println);
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleMarkEnrollmentCompleted(Scanner scanner, EnrollmentService enrollmentService) {
        System.out.print("Enter Enrollment ID: ");
        Integer enrollmentId = readInt(scanner);
        if (enrollmentId == null) {
            return;
        }

        try {
            enrollmentService.markCompleted(enrollmentId);
            System.out.println("Enrollment marked as completed.");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void handleCancelEnrollment(Scanner scanner, EnrollmentService enrollmentService) {
        System.out.print("Enter Enrollment ID: ");
        Integer enrollmentId = readInt(scanner);
        if (enrollmentId == null) {
            return;
        }

        try {
            enrollmentService.cancelEnrollment(enrollmentId);
            System.out.println("Enrollment cancelled.");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static Integer readInt(Scanner scanner) {
        String raw = scanner.nextLine().trim();
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return null;
        }
    }

    private static void printMainMenu() {
        System.out.println();
        System.out.println("===== " + AppConstants.APP_NAME + " =====");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }

    private static void printStudentMenu() {
        System.out.println();
        System.out.println("===== Student Management =====");
        System.out.println("1. Add New Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Deactivate Student");
        System.out.println("0. Back");
        System.out.print("Enter choice: ");
    }

    private static void printCourseMenu() {
        System.out.println();
        System.out.println("===== Course Management =====");
        System.out.println("1. Add New Course");
        System.out.println("2. View All Courses");
        System.out.println("3. Search Course by ID");
        System.out.println("4. Update Course");
        System.out.println("5. Toggle Course Status (Active/Inactive)");
        System.out.println("0. Back");
        System.out.print("Enter choice: ");
    }

    private static void printEnrollmentMenu() {
        System.out.println();
        System.out.println("===== Enrollment Management =====");
        System.out.println("1. Enroll Student in Course");
        System.out.println("2. View Enrollments for Student");
        System.out.println("3. Mark Enrollment as Completed");
        System.out.println("4. Cancel Enrollment");
        System.out.println("0. Back");
        System.out.print("Enter choice: ");
    }
}
