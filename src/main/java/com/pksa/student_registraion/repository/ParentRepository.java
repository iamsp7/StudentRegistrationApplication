package com.pksa.student_registraion.repository;

import com.pksa.student_registraion.entity.Parent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ParentRepository extends JpaRepository<Parent, Long> {

    Optional<Parent> findByEmail(String email);

    List<Parent> findByStudent_StudentId(Long studentId);

    List<Parent> findByDeletedFalse(); // Fetch only active (non-deleted) parents

    Optional<Parent> findByParentIdAndDeletedFalse(Long parentId); // Fetch a parent if it's not deleted
}
