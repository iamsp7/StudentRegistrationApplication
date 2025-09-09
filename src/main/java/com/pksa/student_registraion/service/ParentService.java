package com.pksa.student_registraion.service;

import com.pksa.student_registraion.entity.Parent;
import com.pksa.student_registraion.entity.Student;
import com.pksa.student_registraion.exception.ParentNotFoundException;
import com.pksa.student_registraion.exception.DuplicateParentException;
import com.pksa.student_registraion.exception.StudentNotFoundException;
import com.pksa.student_registraion.repository.ParentRepository;
import com.pksa.student_registraion.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ParentService {

    @Autowired
    private ParentRepository parentRepository;

    @Autowired
    private StudentRepository studentRepository;

    public Parent addParent(Parent parent) {
        if (parent.getStudent() == null || parent.getStudent().getStudentId() == null) {
            throw new IllegalArgumentException("Student information is required to add a parent.");
        }

        Student student = studentRepository.findById(parent.getStudent().getStudentId())
                .orElseThrow(() -> new StudentNotFoundException("Student not found with ID: " + parent.getStudent().getStudentId()));

        Optional<Parent> existingParent = parentRepository.findByEmail(parent.getEmail());
        if (existingParent.isPresent() && existingParent.get().getStudent().getStudentId().equals(student.getStudentId())) {
            throw new DuplicateParentException("Parent with email " + parent.getEmail() + " already exists for this student.");
        }

        parent.setStudent(student);
        return parentRepository.save(parent);
    }

    public List<Parent> getAllParents() {
        return parentRepository.findAll();
    }

    public Parent getParentById(Long id) {
        return parentRepository.findById(id)
                .orElseThrow(() -> new ParentNotFoundException("Parent not found with ID: " + id));
    }

    public String deleteParent(Long parentId) {
        Parent parent = getParentById(parentId);
        parent.setDeleted(true);  // Soft delete
        parentRepository.save(parent);
        return "Parent soft deleted successfully";
    }

    public String restoreParent(Long parentId) {
        Parent parent = parentRepository.findById(parentId)
                .orElseThrow(() -> new RuntimeException("Parent not found"));
        parent.setDeleted(false);  // Restore the parent
        parentRepository.save(parent);
        return "Parent restored successfully";
    }

    public List<Parent> getParentsByStudentId(Long studentId) {
        List<Parent> parents = parentRepository.findByStudent_StudentId(studentId);
        if (parents.isEmpty()) {
            throw new ParentNotFoundException("No parents found for student ID: " + studentId);
        }
        return parents;
    }
}
