package com.pksa.student_registraion.controller;

import com.pksa.student_registraion.entity.Parent;
import com.pksa.student_registraion.service.ParentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/parent")
@Validated
public class ParentController {

    private static final Logger logger = LoggerFactory.getLogger(ParentController.class);

    @Autowired
    private ParentService parentService;

    @PostMapping("/add")
    public Parent addParent(@Valid @RequestBody Parent parent) {
        try {
            return parentService.addParent(parent);
        } catch (Exception e) {
            logger.error("Error adding parent: {}", e.getMessage());
            throw new RuntimeException("Failed to add parent.");
        }
    }

    @GetMapping("/all")
    public List<Parent> getAllParents() {
        try {
            return parentService.getAllParents();
        } catch (Exception e) {
            logger.error("Error fetching all parents: {}", e.getMessage());
            throw new RuntimeException("Failed to retrieve parents.");
        }
    }

    @GetMapping("/{id}")
    public Parent getParentById(@PathVariable Long id) {
        try {
            return parentService.getParentById(id);
        } catch (Exception e) {
            logger.error("Error fetching parent with ID {}: {}", id, e.getMessage());
            throw new RuntimeException("Parent not found.");
        }
    }

    @DeleteMapping("/delete/{id}")
    public String deleteParent(@PathVariable Long id) {
        try {
            parentService.deleteParent(id);
            return "Parent deleted successfully";
        } catch (Exception e) {
            logger.error("Error deleting parent with ID {}: {}", id, e.getMessage());
            throw new RuntimeException("Failed to delete parent.");
        }
    }
}
