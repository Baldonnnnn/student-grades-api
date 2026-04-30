package com.rafael.studentgrades.controller;

import com.rafael.studentgrades.dto.GradeDTO;
import com.rafael.studentgrades.dto.StudentDTO;
import com.rafael.studentgrades.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public ResponseEntity<List<StudentDTO>> findAll() {
        return ResponseEntity.ok(studentService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.findById(id));
    }

    @PostMapping
    public ResponseEntity<StudentDTO> create(@Valid @RequestBody StudentDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> update(@PathVariable Long id, @Valid @RequestBody StudentDTO dto) {
        return ResponseEntity.ok(studentService.update(id, dto));
    }

    @GetMapping("/{id}/grades")
    public ResponseEntity<List<GradeDTO>> getGrades(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getGrades(id));
    }

    @PostMapping("/{id}/grades")
    public ResponseEntity<GradeDTO> addGrade(@PathVariable Long id,
                                              @Valid @RequestBody GradeDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.addGrade(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        studentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
