package com.rafael.studentgrades.dto;

import com.rafael.studentgrades.model.Grade;
import jakarta.validation.constraints.*;

public class GradeDTO {

    private Long id;

    @NotBlank(message = "Disciplina é obrigatória")
    private String subject;

    @NotNull(message = "Nota é obrigatória")
    @DecimalMin("0.0")
    @DecimalMax("10.0")
    private Double value;

    private String situation;
    private Long studentId;

    public GradeDTO() {}

    public GradeDTO(Grade grade) {
        this.id = grade.getId();
        this.subject = grade.getSubject();
        this.value = grade.getValue();
        this.situation = grade.getSituation();
        this.studentId = grade.getStudent().getId();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public Double getValue() { return value; }
    public void setValue(Double value) { this.value = value; }

    public String getSituation() { return situation; }
    public void setSituation(String situation) { this.situation = situation; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
}
