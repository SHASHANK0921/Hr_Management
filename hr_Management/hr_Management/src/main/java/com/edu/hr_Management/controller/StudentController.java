package com.edu.hr_Management.controller;

import java.util.List;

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

import com.edu.hr_Management.entity.Student;
import com.edu.hr_Management.service.StudentService;

@RestController
@RequestMapping("/api/student")
public class StudentController {

	@Autowired
	private StudentService studentService;

//	POST http://localhost:8080/api/student
	@PostMapping
	public Student createStudent(@RequestBody Student s) {
		return studentService.createStudent(s);
	}

//	GET http://localhost:8080/api/student/1
	@GetMapping("/{id}")
	public Student getStudentById(@PathVariable Long id) {
		return studentService.getStudentById(id);
	}

//	GET http://localhost:8080/api/student/byName?name=Shashank
	@GetMapping("/byName")
	public List<Student> getStudentByName(@RequestParam String name) {
		return studentService.getStudentByName(name);
	}

//	GET http://localhost:8080/api/student/byEmail?email=shashank@gmail.com
	@GetMapping("/byEmail")
	public Student getStudentByEmail(@RequestParam String email) {
		return studentService.getStudentByEmail(email);
	}

//	GET http://localhost:8080/api/student/byContact?contact=9876543210
	@GetMapping("/byContact")
	public Student getStudentByContact(@RequestParam String contact) {
		return studentService.getStudentByContactNumber(contact);
	}

//	GET http://localhost:8080/api/student
	@GetMapping
	public List<Student> getAll() {
		return studentService.getAll();
	}

//	PUT http://localhost:8080/api/student/1
	@PutMapping("/{id}")
	public String updateStudent(@PathVariable Long id, @RequestBody Student student) {
		return studentService.updateStudent(id, student);
	}

//	DELETE http://localhost:8080/api/student/1
	@DeleteMapping("/{id}")
	public String deleteStudent(@PathVariable Long id) {
		return studentService.deleteStudent(id);
	}
}
