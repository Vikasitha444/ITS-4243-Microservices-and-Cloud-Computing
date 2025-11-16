package com.janith.studentmanagement.service;

import com.janith.studentmanagement.dto.StudentDTO;
import com.janith.studentmanagement.entity.Student;

import java.util.List;

public interface StudentService {
    
    Student createStudent(StudentDTO studentDTO);
    
    Student getStudentById(Long id);
    
    List<Student> getAllStudents();
    
    Student updateStudent(Long id, StudentDTO studentDTO);
    
    void deleteStudent(Long id);
}
