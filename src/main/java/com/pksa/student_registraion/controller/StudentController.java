package com.pksa.student_registraion.controller;

import com.pksa.student_registraion.entity.Student;
import com.pksa.student_registraion.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/student")
@Validated
public class StudentController {

    private static final Logger logger = LoggerFactory.getLogger(StudentController.class);

    @Autowired
    private StudentService studentService;

    @PostMapping("/signup")
    public Student signup(@Valid @RequestBody Student student) {
        try {
            logger.info("Received signup request for email: {}", student.getStudentEmail());
            return studentService.signup(student);
        } catch (Exception e) {
            logger.error("Error during signup: {}", e.getMessage());
            throw new RuntimeException("Signup failed. Please try again.");
        }
    }

    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password) {
        try {
            logger.info("Login attempt for email: {}", email);
            return studentService.login(email, password);
        } catch (Exception e) {
            logger.error("Login failed for email: {} - {}", email, e.getMessage());
            throw new RuntimeException("Login failed. Invalid credentials.");
        }
    }

    @GetMapping("/{id}")
    public Student getStudentWithParents(@PathVariable Long id) {
        try {
            return studentService.getStudentById(id);
        } catch (Exception e) {
            logger.error("Error fetching student with ID {}: {}", id, e.getMessage());
            throw new RuntimeException("Student not found.");
        }
    }

    @PutMapping("/update")
    public Student updateStudent(@Valid @RequestBody Student student) {
        try {
            logger.info("Updating student with ID: {}", student.getStudentId());
            return studentService.updateStudent(student);
        } catch (Exception e) {
            logger.error("Error updating student with ID {}: {}", student.getStudentId(), e.getMessage());
            throw new RuntimeException("Update failed.");
        }
    }

    @DeleteMapping("/delete/{id}")
    public String softDeleteStudent(@PathVariable Long id) {
        return studentService.deleteStudent(id);
    }
    
    @GetMapping("/all")
    public List<Student> getAllActiveStudents() {
        return studentService.getAllStudents(); // Get only non-deleted students
    }
}
