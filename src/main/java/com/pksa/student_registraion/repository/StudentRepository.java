package com.pksa.student_registraion.repository;

import com.pksa.student_registraion.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByStudentEmail(String email);
    Optional<Student> findById(Long studentId);
    List<Student> findAllByDeletedFalse();  
    Optional<Student> findByStudentEmailAndDeletedFalse(String email);
   
    Optional<Student> findByIdAndDeletedFalse(Long studentId); // Excludes deleted students
	
	List<Student> findByIsActiveTrue();
	@Query("SELECT s FROM Student s WHERE s.isActive = true")
	List<Student> findAllActiveStudents();


}

