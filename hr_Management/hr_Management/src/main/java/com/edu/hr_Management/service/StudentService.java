package com.edu.hr_Management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edu.hr_Management.entity.Student;
import com.edu.hr_Management.repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	private StudentRepository studentRepository;

	// CREATE
	public Student createStudent(Student s) {
		return studentRepository.save(s);
	}

	// READ BY ID
	public Student getStudentById(Long id) {
		return studentRepository.findById(id).orElse(null);
	}

	// READ ALL
	public List<Student> getAll() {
		return studentRepository.findAll();
	}

	// READ BY NAME
	public List<Student> getStudentByName(String name) {
		return studentRepository.findByName(name);
	}

	// READ BY EMAIL
	public Student getStudentByEmail(String email) {
		return studentRepository.findByEmail(email).orElse(null);
	}

	// READ BY CONTACT
	public Student getStudentByContactNumber(String contactNumber) {
		return studentRepository.findByContactNumber(contactNumber).orElse(null);
	}

	// DELETE
	public String deleteStudent(Long id) {
		Student s = studentRepository.findById(id).orElse(null);
		if (s != null) {
			studentRepository.delete(s);
			return "Student deleted successfully!";
		}
		return "Student not found!";
	}

	// UPDATE
	public String updateStudent(Long id, Student newStudent) {

		Student s = studentRepository.findById(id).orElse(null);
		if (s != null) {

			s.setName(newStudent.getName());
			s.setEmail(newStudent.getEmail());
			s.setContactNumber(newStudent.getContactNumber());
			s.setDegree(newStudent.getDegree());
			s.setMasters(newStudent.getMasters());
			s.setTenthPercentage(newStudent.getTenthPercentage());
			s.setTwelthPercentage(newStudent.getTwelthPercentage());
			s.setDegreePercentage(newStudent.getDegreePercentage());
			s.setMasterPercentage(newStudent.getMasterPercentage());
			s.setYop(newStudent.getYop());

			studentRepository.save(s);

			return "Student updated successfully!";
		}
		return "Student not found!";
	}

}
