package com.rafael.studentgrades.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "grades")
public class Grade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Disciplina é obrigatória")
    private String subject;

    @NotNull(message = "Nota é obrigatória")
    @DecimalMin(value = "0.0", message = "Nota mínima é 0")
    @DecimalMax(value = "10.0", message = "Nota máxima é 10")
    private Double value;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    // Constructors
    public Grade() {}

    public Grade(String subject, Double value, Student student) {
        this.subject = subject;
        this.value = value;
        this.student = student;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public Double getValue() { return value; }
    public void setValue(Double value) { this.value = value; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public String getSituation() {
        if (value >= 7.0) return "APROVADO";
        if (value >= 5.0) return "RECUPERAÇÃO";
        return "REPROVADO";
    }
}
