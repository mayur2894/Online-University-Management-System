package com.example.university.controller;

import com.example.university.entity.Enrollment;
import com.example.university.entity.Student;
import com.example.university.repository.EnrollmentRepository;
import com.example.university.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService service;

    

    @Autowired
    private EnrollmentRepository enrollmentRepository;
    
    @PostMapping("/add")
    public Student addStudent(@RequestBody Student student){
        return service.saveStudent(student);
    }

    @GetMapping("/all")
    public List<Student> getStudents(){
        return service.getAllStudents();
        
    }
    
    @PostMapping("/enroll")
    public Enrollment enrollCourse(@RequestBody Enrollment enrollment){
        return enrollmentRepository.save(enrollment);
    }

}