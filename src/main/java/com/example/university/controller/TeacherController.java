package com.example.university.controller;

import com.example.university.entity.Result;
import com.example.university.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/teacher")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    @PostMapping("/addMarks")
    public Result addMarks(@RequestBody Result result){
        return teacherService.addMarks(result);
    }

}