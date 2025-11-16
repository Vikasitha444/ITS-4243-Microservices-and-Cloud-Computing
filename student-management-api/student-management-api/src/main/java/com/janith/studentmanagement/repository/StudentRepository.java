package com.janith.studentmanagement.repository;

import com.janith.studentmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    
    // Check if email already exists
    boolean existsByEmail(String email);
    
    // Find student by email
    Optional<Student> findByEmail(String email);
}
