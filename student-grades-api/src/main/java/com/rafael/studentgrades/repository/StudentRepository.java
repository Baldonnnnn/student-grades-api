package com.rafael.studentgrades.repository;

import com.rafael.studentgrades.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);
    Optional<Student> findByRegistration(String registration);
    boolean existsByEmail(String email);
    boolean existsByRegistration(String registration);
}
