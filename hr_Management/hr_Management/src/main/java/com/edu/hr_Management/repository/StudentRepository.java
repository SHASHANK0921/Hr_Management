package com.edu.hr_Management.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.edu.hr_Management.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
	
	List<Student> findByName(String name);
	Optional<Student> findByContactNumber(String contactNumber);
	Optional<Student> findByEmail(String email);
	
	
	

}
