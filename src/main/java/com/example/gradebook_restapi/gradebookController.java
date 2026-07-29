package com.example.gradebook_restapi;

import org.springframework.web.bind.annotation.RestController;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
public class gradebookController {

    
    RegistrationService registrationService;

    public gradebookController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping("/addStudent")
    public ResponseEntity<Student> insertStudent(@RequestBody Student entity) {
        Student savedStudent = new Student(entity.getFirstName(), entity.getLastName(), entity.getStudentId());
    
        registrationService.insertStudentIntoDatabase(savedStudent);
        return new ResponseEntity<>(savedStudent, org.springframework.http.HttpStatus.CREATED);
    }
    @PostMapping("/addCourse")
    public ResponseEntity<Course> insertCourse(@RequestBody Course entity) {
        Course savedCourse = new Course(entity.getCourseCode(), entity.getTitle(), entity.getCreditHours());
        registrationService.insertCourseIntoDatabase(savedCourse);
        return new ResponseEntity<>(savedCourse, org.springframework.http.HttpStatus.CREATED);
    }
    @PostMapping("/enrollStudent")
    public ResponseEntity<Student> enrollStudent(@RequestBody Student student, @RequestBody Course course, @RequestBody double grade) {
        registrationService.insertEnrollmentIntoDatabase(student, course, grade);
        return new ResponseEntity<>(student, org.springframework.http.HttpStatus.CREATED);
    }
    @PostMapping("/enrollStudentv2")
    public ResponseEntity<Student> enrollStudentv2(@RequestParam String studentId, @RequestParam String courseCode) {
        Student student = registrationService.findStudentById(studentId);
        Course course = registrationService.findCourseByCode(courseCode);
        registrationService.insertEnrollmentIntoDatabase(student, course, 0.0);
        return new ResponseEntity<>(student, org.springframework.http.HttpStatus.CREATED);
    }
    @PostMapping("/assignGrade")
    public ResponseEntity<Student> assignGrade(@RequestParam String studentId, @RequestParam String courseCode, @RequestParam double grade) {
        Student student = registrationService.findStudentById(studentId);
        Course course = registrationService.findCourseByCode(courseCode);
        registrationService.assignGrade(student, course, grade);
        return new ResponseEntity<>(student, org.springframework.http.HttpStatus.CREATED);
    }
    @GetMapping("/findStudent")
    public ResponseEntity<Student> findStudent(@RequestParam String param) {
        Student student = registrationService.findStudentById(param);
        if (student != null) {
            return new ResponseEntity<>(student, org.springframework.http.HttpStatus.OK);
        } else {
            return new ResponseEntity<>(org.springframework.http.HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/findCourse")
    public ResponseEntity<Course> findCourse(@RequestParam String param) {
        Course course = registrationService.findCourseByCode(param);
        if (course != null) {
            return new ResponseEntity<>(course, org.springframework.http.HttpStatus.OK);
        } else {
            return new ResponseEntity<>(org.springframework.http.HttpStatus.NOT_FOUND);
        }
    }
    
    @GetMapping("/calculateGPA")
    public ResponseEntity<Double> calculateGPA(@RequestParam String studentId) {
        Student student = registrationService.findStudentById(studentId);
        if (student != null) {
            double gpa = registrationService.calculateGPA(student);
            return new ResponseEntity<>(gpa, org.springframework.http.HttpStatus.OK);
        } else {
            return new ResponseEntity<>(org.springframework.http.HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/totalCreditHoursv2")
    public ResponseEntity<Integer> totalCreditHoursv2(@RequestParam String studentId) {
        Student student = registrationService.findStudentById(studentId);
        if (student != null) {
            int totalCreditHours = registrationService.totalCreditHours(student);
            return new ResponseEntity<>(totalCreditHours, org.springframework.http.HttpStatus.OK);
        } else {
            return new ResponseEntity<>(org.springframework.http.HttpStatus.NOT_FOUND);
        }
    }
}