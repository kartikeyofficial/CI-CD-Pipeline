package com.CICD.controller;

import com.CICD.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/students")
public class StudentController {
    private StudentService studentService;


    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    @GetMapping
    ResponseEntity<String> getStudent(){
        studentService.getStudent();
        return ResponseEntity.ok("Student Created finally Successfully");
    }
}
