package com.example.studentapi.controller;

import com.example.studentapi.model.Student;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    // In-memory storage: data is lost when the application stops
    private final Map<Integer, Student> students = new ConcurrentHashMap<>();

    // Create
    @PostMapping
    public ResponseEntity<Object> addStudent(@Valid @RequestBody Student student) {
        if (students.putIfAbsent(student.getId(), student) != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Student with ID " + student.getId() + " already exists"));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    // Read all
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(new ArrayList<>(students.values()));
    }

    // Read one
    @GetMapping("/{id}")
    public ResponseEntity<Object> getStudentById(@PathVariable("id") Integer id) {
        Student student = students.get(id);
        if (student == null) {
            return notFound(id);
        }
        return ResponseEntity.ok(student);
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<Object> updateStudent(@PathVariable("id") Integer id,
                                                @Valid @RequestBody Student student) {
        if (!students.containsKey(id)) {
            return notFound(id);
        }
        student.setId(id); // the ID in the URL is used
        students.put(id, student);
        return ResponseEntity.ok(student);
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteStudent(@PathVariable("id") Integer id) {
        if (students.remove(id) == null) {
            return notFound(id);
        }
        return ResponseEntity.ok(Map.of("message", "Student deleted successfully"));
    }

    private ResponseEntity<Object> notFound(Integer id) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("message", "Student with ID " + id + " not found"));
    }
}
