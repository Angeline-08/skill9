package com.klu.controller;

import com.klu.entity.Student;
import com.klu.exception.StudentNotFoundException;
import com.klu.exception.InvalidInputException;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    private static final Map<Integer, Student> studentDB = new HashMap<>();

    static {
        studentDB.put(1, new Student(1, "Angie", "AI"));
        studentDB.put(2, new Student(2, "John", "Data Science"));
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {

        int studentId;

        try {
            studentId = Integer.parseInt(id);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Invalid ID format. Please enter a number.");
        }

        if (!studentDB.containsKey(studentId)) {
            throw new StudentNotFoundException("Student with ID " + studentId + " not found.");
        }

        return studentDB.get(studentId);
    }
}
