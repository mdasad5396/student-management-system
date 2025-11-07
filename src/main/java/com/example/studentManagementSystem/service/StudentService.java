package com.example.studentManagementSystem.service;

import com.example.studentManagementSystem.payload.StudentDTO;
import com.example.studentManagementSystem.payload.StudentResponse;

public interface StudentService {
    StudentResponse getAllStudent(Integer pageSize,Integer pageNumber,String sortBy,String sortOrder);
    StudentResponse getStudentById(Long studentId);
    StudentDTO addStudent(StudentDTO studentDTO);
    StudentDTO updateStudent(StudentDTO studentDTO, Long studentId);
    StudentDTO deleteStudent(Long studentId);
}
