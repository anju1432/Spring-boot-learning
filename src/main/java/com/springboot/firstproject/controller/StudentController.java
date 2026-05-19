package com.springboot.firstproject.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.firstproject.bean.Student;

@RestController
public class StudentController {
	
	@GetMapping("student")
	public Student getStudent() {
		Student student = new Student(1,"anju","kollam");
		
		return student;
	}

}
