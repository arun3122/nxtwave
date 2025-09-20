package com.example.student.controller;

import com.example.student.service.StudentH2Service;
import com.example.student.model.Student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;


@RestController
public class StudentController {

    @Autowired
    public StudentH2Service studentObj;

    @GetMapping("/students")
    public ArrayList<Student> getStudents() {
        return studentObj.getStudents();
    }
}