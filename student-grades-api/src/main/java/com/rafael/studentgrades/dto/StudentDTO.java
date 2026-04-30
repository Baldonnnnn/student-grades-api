package com.rafael.studentgrades.dto;

import com.rafael.studentgrades.model.Student;
import jakarta.validation.constraints.*;

import java.util.List;
import java.util.stream.Collectors;

public class StudentDTO {

    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    private String name;

    @NotBlank
    @Email(message = "E-mail inválido")
    private String email;

    @NotBlank
    private String registration;

    private double average;
    private List<GradeDTO> grades;

    public StudentDTO() {}

    public StudentDTO(Student student) {
        this.id = student.getId();
        this.name = student.getName();
        this.email = student.getEmail();
        this.registration = student.getRegistration();
        this.average = Math.round(student.getAverage() * 10.0) / 10.0;
        this.grades = student.getGrades().stream().map(GradeDTO::new).collect(Collectors.toList());
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRegistration() { return registration; }
    public void setRegistration(String registration) { this.registration = registration; }

    public double getAverage() { return average; }
    public void setAverage(double average) { this.average = average; }

    public List<GradeDTO> getGrades() { return grades; }
    public void setGrades(List<GradeDTO> grades) { this.grades = grades; }
}
