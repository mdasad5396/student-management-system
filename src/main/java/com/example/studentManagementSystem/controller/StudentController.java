package com.example.studentManagementSystem.controller;

import com.example.studentManagementSystem.config.AppConst;
import com.example.studentManagementSystem.payload.StudentDTO;
import com.example.studentManagementSystem.payload.StudentResponse;
import com.example.studentManagementSystem.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping("/api/admin/student")
    public ResponseEntity<StudentDTO> addStudent(@Valid @RequestBody StudentDTO studentDTO){
        StudentDTO savedStudentDTO = studentService.addStudent(studentDTO);
        return new ResponseEntity<>(savedStudentDTO, HttpStatus.CREATED);
    }

    @GetMapping("/api/public/student")
    public ResponseEntity<StudentResponse> getAllStudent(@RequestParam(name = "pageNumber",defaultValue = AppConst.PAGE_NUMBER,required = false)Integer pageNumber,
                                                         @RequestParam(name = "pageSize",defaultValue = AppConst.PAGE_SIZE,required = false)Integer pageSize,
                                                         @RequestParam(name = "sortBy",defaultValue = AppConst.SORT_STUDENT_BY,required = false)String sortBy,
                                                         @RequestParam(name = "sortOrder",defaultValue = AppConst.SORT_DIR,required = false)String sortOrder){
        StudentResponse studentResponse = studentService.getAllStudent(pageNumber,pageSize,sortBy,sortOrder);
        return new ResponseEntity<>(studentResponse,HttpStatus.OK);
    }

    @GetMapping("/api/public/student/{studentId}")
    public ResponseEntity<StudentResponse> getStudentById(@PathVariable Long studentId){
        StudentResponse studentResponse = studentService.getStudentById(studentId);
        return new ResponseEntity<>(studentResponse,HttpStatus.OK);
    }

    @PutMapping("/api/admin/student/{studentId}")
    public ResponseEntity<StudentDTO> updateStudent(@Valid @RequestBody StudentDTO studentDTO,@PathVariable Long studentId){
        StudentDTO updateStudent = studentService.updateStudent(studentDTO,studentId);
        return new ResponseEntity<>(updateStudent,HttpStatus.OK);
    }

    @DeleteMapping("/api/admin/student/{studentId}")
    public ResponseEntity<StudentDTO> deleteStudent(@PathVariable Long studentId){
        StudentDTO deleteStudent = studentService.deleteStudent(studentId);
        return new ResponseEntity<>(deleteStudent,HttpStatus.OK);
    }
}
