package com.fsd1.api_demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @GetMapping
    public String getAllStudents() {
        return "Get all students";
    }

    @GetMapping("/{id}")
    public String getStudentById(@PathVariable Long id) {
        return "showing student details of id:" + id;
    }

    @PostMapping
    public String addStudent(@RequestBody String s) {
        return s;
    }

    @PutMapping("/{id}")
    public String updateStudentById(@PathVariable Long id) {
        return "update student by ID:" + id;
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        return "delete student by id:" + id;
    }

}
