package com.rafael.studentgrades.service;

import com.rafael.studentgrades.dto.GradeDTO;
import com.rafael.studentgrades.dto.StudentDTO;
import com.rafael.studentgrades.exception.BusinessException;
import com.rafael.studentgrades.exception.ResourceNotFoundException;
import com.rafael.studentgrades.model.Grade;
import com.rafael.studentgrades.model.Student;
import com.rafael.studentgrades.repository.GradeRepository;
import com.rafael.studentgrades.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final GradeRepository gradeRepository;

    public StudentService(StudentRepository studentRepository, GradeRepository gradeRepository) {
        this.studentRepository = studentRepository;
        this.gradeRepository = gradeRepository;
    }

    public List<StudentDTO> findAll() {
        return studentRepository.findAll().stream()
                .map(StudentDTO::new)
                .collect(Collectors.toList());
    }

    public StudentDTO findById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado com id: " + id));
        return new StudentDTO(student);
    }

    @Transactional
    public StudentDTO create(StudentDTO dto) {
        if (studentRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("E-mail já cadastrado: " + dto.getEmail());
        }
        if (studentRepository.existsByRegistration(dto.getRegistration())) {
            throw new BusinessException("Matrícula já cadastrada: " + dto.getRegistration());
        }
        Student student = new Student(dto.getName(), dto.getEmail(), dto.getRegistration());
        return new StudentDTO(studentRepository.save(student));
    }

    @Transactional
    public StudentDTO update(Long id, StudentDTO dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado com id: " + id));
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        return new StudentDTO(studentRepository.save(student));
    }

    @Transactional
    public GradeDTO addGrade(Long studentId, GradeDTO dto) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado com id: " + studentId));
        Grade grade = new Grade(dto.getSubject(), dto.getValue(), student);
        return new GradeDTO(gradeRepository.save(grade));
    }

    public List<GradeDTO> getGrades(Long studentId) {
        if (!studentRepository.existsById(studentId)) {
            throw new ResourceNotFoundException("Aluno não encontrado com id: " + studentId);
        }
        return gradeRepository.findByStudentId(studentId)
                .stream().map(GradeDTO::new).collect(Collectors.toList());
    }

    public void delete(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Aluno não encontrado com id: " + id);
        }
        studentRepository.deleteById(id);
    }
}
