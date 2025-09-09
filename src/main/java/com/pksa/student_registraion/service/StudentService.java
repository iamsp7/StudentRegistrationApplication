package com.pksa.student_registraion.service;

import com.pksa.student_registraion.entity.Student;
import com.pksa.student_registraion.exception.StudentNotFoundException;
import com.pksa.student_registraion.exception.DuplicateEmailException;
import com.pksa.student_registraion.repository.StudentRepository;

import jakarta.transaction.Transactional;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private static final Logger logger = LoggerFactory.getLogger(StudentService.class);

    @Autowired
    private StudentRepository studentRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public Student signup(Student student) {
        if (student.getStudentPassword() == null || student.getStudentPassword().isEmpty()) {
            throw new RuntimeException("Password cannot be null or empty");
        }

        if (studentRepository.findByStudentEmail(student.getStudentEmail()).isPresent()) {
            throw new DuplicateEmailException("Email already exists: " + student.getStudentEmail());
        }

        student.setStudentPassword(passwordEncoder.encode(student.getStudentPassword()));
        studentRepository.save(student);
        logger.info("New student registered: {}", student.getStudentEmail());
        return student;
    }


    public String login(String email, String password) {
        Student student = studentRepository.findByStudentEmail(email)
                .orElseThrow(() -> new StudentNotFoundException("User not found with email: " + email));

        if (!passwordEncoder.matches(password, student.getStudentPassword())) {
            throw new StudentNotFoundException("Invalid credentials for email: " + email);
        }

        logger.info("Login successful for email: {}", email);
        return "Login successful";
    }

    public String deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with ID: " + id));

        student.setDeleted(true);  // Soft delete (mark as deleted)
        studentRepository.save(student);
        return "Student soft deleted successfully";
    }


    public Student updateStudent(Student updatedStudent) {
        Student existingStudent = studentRepository.findById(updatedStudent.getStudentId())
                .orElseThrow(() -> new StudentNotFoundException("Student not found with ID: " + updatedStudent.getStudentId()));

        existingStudent.setStudentName(updatedStudent.getStudentName());
        existingStudent.setStudentMobileNo(updatedStudent.getStudentMobileNo());
        existingStudent.setStudentEmail(updatedStudent.getStudentEmail());

        // Only update password if a new one is provided
        if (updatedStudent.getStudentPassword() != null && !updatedStudent.getStudentPassword().isEmpty() &&
            !passwordEncoder.matches(updatedStudent.getStudentPassword(), existingStudent.getStudentPassword())) {
            existingStudent.setStudentPassword(passwordEncoder.encode(updatedStudent.getStudentPassword()));
        }

        logger.info("Updated student with ID: {}", updatedStudent.getStudentId());
        return studentRepository.save(existingStudent);
    }

   
    public List<Student> getAllStudents() {
        return studentRepository.findAllActiveStudents();  // Get only non-deleted students
    }

   

    @Transactional
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with ID: " + id));
    }
}
