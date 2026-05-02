package com.airtribe.learntrack.service;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.enums.CourseStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;

public class CourseService {
    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public Course addCourse(String name, String description, int durationInWeeks) {
        InputValidator.validateNotEmpty(name, "Course Name");
        InputValidator.validateNotEmpty(description, "Description");
        InputValidator.validatePositive(durationInWeeks, "Duration in weeks");
        Course course = new Course(IdGenerator.getNextCourseId(), name, description, durationInWeeks);
        repository.save(course);
        return course;
    }

    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    public Course findCourseById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(String.format(AppConstants.COURSE_NOT_FOUND, id)));
    }

    public void toggleCourseStatus(int id) {
        Course course = findCourseById(id);
        if (course.getStatus() == CourseStatus.ACTIVE) {
            course.setStatus(CourseStatus.INACTIVE);
        } else {
            course.setStatus(CourseStatus.ACTIVE);
        }
    }

    public void updateCourse(int id, String name, String description, int duration) {
        InputValidator.validateNotEmpty(name, "Course Name");
        InputValidator.validateNotEmpty(description, "Description");
        InputValidator.validatePositive(duration, "Duration in weeks");
        Course course = findCourseById(id);
        course.setCourseName(name);
        course.setDescription(description);
        course.setDurationInWeeks(duration);
    }
}

