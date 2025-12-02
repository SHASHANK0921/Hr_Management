package com.edu.hr_Management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.edu.hr_Management.entity.RequirementStudent;
import com.edu.hr_Management.entity.Student;
import com.edu.hr_Management.entity.Requirement;

public interface RequirementStudentRepository extends JpaRepository<RequirementStudent, Long> {

	List<RequirementStudent> findByStudent(Student student);

	List<RequirementStudent> findByRequirement(Requirement requirement);
}
