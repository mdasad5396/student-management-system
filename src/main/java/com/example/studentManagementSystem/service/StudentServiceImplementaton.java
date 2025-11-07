package com.example.studentManagementSystem.service;

import com.example.studentManagementSystem.execptions.APIException;
import com.example.studentManagementSystem.execptions.ResourceNotFoundException;
import com.example.studentManagementSystem.model.Student;
import com.example.studentManagementSystem.payload.StudentDTO;
import com.example.studentManagementSystem.payload.StudentResponse;
import com.example.studentManagementSystem.repository.StudentRepositry;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImplementaton implements StudentService {

    @Autowired
    private StudentRepositry studentRepositry;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public StudentResponse getAllStudent(Integer pageNumber, Integer pageSize,String sortBy, String sortOrder) {
        Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() :
                Sort.by(sortBy).descending();
        Pageable pageDetails = PageRequest.of(pageNumber,pageSize,sortByAndOrder);
        Page<Student> studentPage = studentRepositry.findAll(pageDetails);
        List<Student> students = studentPage.getContent();
        if (students.isEmpty()){
            throw new APIException("No student Added yet");
        }
        List<StudentDTO>studentDTOS = students.stream().
                map(student -> modelMapper.map(student, StudentDTO.class)).toList();
        StudentResponse studentResponse = new StudentResponse();
        studentResponse.setContent(studentDTOS);
        studentResponse.setPageNumber(studentPage.getNumber());
        studentResponse.setPageSize(studentPage.getSize());
        studentResponse.setTotalElement(studentPage.getTotalElements());
        studentResponse.setTotalPage(studentPage.getTotalPages());
        studentResponse.setLastPage(studentPage.isLast());
        return studentResponse;
    }

    @Override
    public StudentResponse getStudentById(Long studentId) {
        Optional<Student> students = studentRepositry.findById(studentId);
        if (students.isEmpty()){
            throw new APIException("No student added yet");
        }
        List<StudentDTO> studentDTOS = students.stream()
                .map(student -> modelMapper.map(student, StudentDTO.class)).toList();
        StudentResponse studentResponse = new StudentResponse();
        studentResponse.setContent(studentDTOS);
        return studentResponse;
    }

    @Override
    public StudentDTO addStudent(StudentDTO studentDTO) {
        Student student = modelMapper.map(studentDTO, Student.class);
        Student studentFromDb = studentRepositry.findByStudentName(student.getStudentName());
        if (studentFromDb != null){
            throw new APIException("Student with name: "+student.getStudentName()+" already added!!!");
        }
        Student savedStudent = studentRepositry.save(student);
        return modelMapper.map(savedStudent, StudentDTO.class);
    }

    @Override
    public StudentDTO updateStudent(StudentDTO studentDTO, Long studentId) {
        Student savedStudent = studentRepositry.findById(studentId).orElseThrow(()-> new APIException("Student Not found"));
        Student student = studentRepositry.findByStudentName(studentDTO.getStudentName());
        if (student != null && !student.getStudentId().equals(studentId)){
            throw new APIException("Student with name : "+student.getStudentName()+" already exists!!");
        }
        savedStudent.setStudentName(studentDTO.getStudentName());
        Student updateStudent = studentRepositry.save(savedStudent);
        return modelMapper.map(updateStudent, StudentDTO.class);
    }

    @Override
    public StudentDTO deleteStudent(Long studentId) {
        Student student = studentRepositry.findById(studentId).orElseThrow(()-> new
                ResourceNotFoundException("student","studentId",studentId));
        studentRepositry.deleteById(studentId);
        return modelMapper.map(student,StudentDTO.class);
    }


}
