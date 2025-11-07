package com.example.studentManagementSystem.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;
    @NotBlank()
    @Size(min = 3,message = "Student name must contain 4 character")
    private String studentName;
    @NotBlank
    @Email(message = "Enter valid email")
    @Column(unique = true)
    private String studentEmail;
    @NotBlank(message = "Enter course name")
    private String studentCourse;
    @NotNull(message = "Age cannot be null")
    private int studentAge;
}
