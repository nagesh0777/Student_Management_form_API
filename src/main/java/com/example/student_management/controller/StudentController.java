package com.example.student_management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.student_management.model.Student;
import com.example.student_management.service.Studentservice;

@RestController // @Controller & @ResponseBody
@RequestMapping("/students")
public class StudentController {
@Autowired
	Studentservice studentservice;

	@PostMapping
	public String AddStudent(@RequestBody Student student) {
		
		return studentservice.Addstudent(student);
	}
	@DeleteMapping("/byd")
	public String removeStudent(@RequestParam long id) {
		return studentservice.removeStudent(id);}
	
		@GetMapping
	public Object fetchAllStudent() {
		return studentservice.fetchAllStudent();
	}
	
	
	@DeleteMapping
	public String removeAllStudent() {
		return studentservice.removeAllStudent();
		
	}
	@GetMapping("byid")
	public Object fetchbyid(@RequestParam long id) {
		return studentservice.fetchbyid(id);
	}
	@PutMapping
	public String updateStudent(@RequestParam long id,@RequestBody Student student) {
		student.setId(id);
		return studentservice.updateStudent(student);
	}
}
