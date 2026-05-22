package com.springboot.firstproject.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.firstproject.bean.Student;

@RestController
public class StudentController {
	
	@GetMapping("student")
	public Student getStudent() {
		Student student = new Student(1,"anju","kollam");
		
		return student;
	}
	//http://localhost:8080/firstapp/students
	@GetMapping("students")
	public List<Student> getStudents() {
		List<Student> students = new ArrayList<>();
		students.add(new Student(1,"Anju","Koyilandy"));
		students.add(new Student(2,"Ammu","Koyilandy"));
		students.add(new Student(3,"Alu","Koyilandy"));
		students.add(new Student(4,"Sabu","Koyilandy"));
		return students;
		
	}
	//http://localhost:8080/firstapp/students/1
	//{id}- URI Template Parameter
	@GetMapping("students/{id}")
	public Student getStudentInfo(@PathVariable("id") int studentId) {
		return new Student(studentId,"Anju","Kollam");
	}
	//http://localhost:8080/firstapp/students/query?id=1
	//query Parameter
	@GetMapping("students/query")
	public Student getStudentInfoDetails(@RequestParam("id") int studentId) {
		return new Student(studentId,"Babu","Kollam");
	}
	//Post request
	//http://localhost:8080/firstapp/students/create
	@PostMapping("students/create")
	@ResponseStatus(HttpStatus.CREATED)
	public void CreateStudent(@RequestBody Student student) {
		
		System.out.println("Name = " +student.getName());
		System.out.println("Address = " +student.getAddress());
		
	}

}
