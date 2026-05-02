package com.airtribe.learntrack.service;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;

public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student addStudent(String firstName, String lastName, String email, String batch) {
        InputValidator.validateNotEmpty(firstName, "First Name");
        InputValidator.validateNotEmpty(lastName, "Last Name");
        InputValidator.validateEmail(email);
        InputValidator.validateNotEmpty(batch, "Batch");
        Student student = new Student(IdGenerator.getNextStudentId(), firstName, lastName, email, batch);
        repository.save(student);
        return student;
    }

    public Student addStudent(String firstName, String lastName, String batch) {
        InputValidator.validateNotEmpty(firstName, "First Name");
        InputValidator.validateNotEmpty(lastName, "Last Name");
        InputValidator.validateNotEmpty(batch, "Batch");
        Student student = new Student(IdGenerator.getNextStudentId(), firstName, lastName, batch);
        repository.save(student);
        return student;
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student findStudentById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(String.format(AppConstants.STUDENT_NOT_FOUND, id)));
    }

    public void updateStudentEmail(int id, String newEmail) {
        InputValidator.validateEmail(newEmail);
        Student student = findStudentById(id);
        student.setEmail(newEmail);
    }

    public void deactivateStudent(int id) {
        Student student = findStudentById(id);
        student.setActive(false);
    }

    public void updateStudentBatch(int id, String newBatch) {
        InputValidator.validateNotEmpty(newBatch, "Batch");
        Student student = findStudentById(id);
        student.setBatch(newBatch);
    }
}

