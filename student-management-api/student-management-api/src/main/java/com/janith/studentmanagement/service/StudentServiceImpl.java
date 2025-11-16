package com.janith.studentmanagement.service;

import com.janith.studentmanagement.dto.StudentDTO;
import com.janith.studentmanagement.entity.Student;
import com.janith.studentmanagement.exception.DuplicateEmailException;
import com.janith.studentmanagement.exception.StudentNotFoundException;
import com.janith.studentmanagement.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    
    private final StudentRepository studentRepository;
    
    @Override
    public Student createStudent(StudentDTO studentDTO) {
        // Check if email already exists
        if (studentRepository.existsByEmail(studentDTO.getEmail())) {
            throw new DuplicateEmailException(studentDTO.getEmail());
        }
        
        // Convert DTO to Entity
        Student student = new Student();
        student.setName(studentDTO.getName());
        student.setEmail(studentDTO.getEmail());
        student.setCourse(studentDTO.getCourse());
        student.setAge(studentDTO.getAge());
        
        // Save and return
        return studentRepository.save(student);
    }
    
    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }
    
    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    
    @Override
    public Student updateStudent(Long id, StudentDTO studentDTO) {
        // Check if student exists
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        
        // Check if email is being changed and if new email already exists
        if (!existingStudent.getEmail().equals(studentDTO.getEmail()) &&
                studentRepository.existsByEmail(studentDTO.getEmail())) {
            throw new DuplicateEmailException(studentDTO.getEmail());
        }
        
        // Update fields
        existingStudent.setName(studentDTO.getName());
        existingStudent.setEmail(studentDTO.getEmail());
        existingStudent.setCourse(studentDTO.getCourse());
        existingStudent.setAge(studentDTO.getAge());
        
        // Save and return
        return studentRepository.save(existingStudent);
    }
    
    @Override
    public void deleteStudent(Long id) {
        // Check if student exists
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        
        studentRepository.deleteById(id);
    }
}
