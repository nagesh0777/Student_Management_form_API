package com.example.student_management.service;

import org.hibernate.mapping.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.*;

import com.example.student_management.exception.invalidexception;
import com.example.student_management.model.Student;
import com.example.student_management.repository.StudentRepository;

@Service
public class Studentservice {
   
    
    @Autowired
    StudentRepository studentRepository; 
    public String Addstudent(Student student) {
    	studentRepository.save(student);
		return "Data inserted Succesfully";
    }
   public String removeStudent(long id) {
	   studentRepository.deleteById(id);
	return "data removed succesulyy";
	   
   }
   public Object fetchAllStudent() {
		java.util.List<Student> list=studentRepository.findAll();
				if(list.isEmpty()) {
					return "NO data found ";	}
				else
				return list;
	}
   
   public String removeAllStudent()  {
	   java.util.List<Student> list=studentRepository.findAll();
	   studentRepository.deleteAll();
	   if(list.isEmpty()) {
		 throw new invalidexception("Inavild tablet is already dropped ");
	   }
		return "data is Empty";
		
	}
   public Optional<Student> fetchbyid(long id) {
	  Optional<Student> o=  studentRepository.findById(id);
	return o;
	}
   
   public String updateStudent(Student student) {
	   Optional<Student> o =studentRepository.findById(student.getId());
	   if (o.isPresent()) {
			studentRepository.save(student);
			return "updated";
		} else
			
			return "no data found with id " + student.getId();
		
   }
}
