package com.edu.hr_Management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.edu.hr_Management.entity.Requirement;
import com.edu.hr_Management.service.RequirementService;

@RestController
@RequestMapping("/api/requirements")
public class RequirementController {

	@Autowired
	private RequirementService requirementService;

//	POST http://localhost:8080/api/requirements
	@PostMapping
	public Requirement create(@RequestBody Requirement requirement) {
		return requirementService.createRequirement(requirement);
	}

//	GET http://localhost:8080/api/requirements
	@GetMapping
	public List<Requirement> getAll() {
		return requirementService.getAllRequirements();
	}

//	GET http://localhost:8080/api/requirements/1
	@GetMapping("/{id}")
	public Requirement getById(@PathVariable Long id) {
		return requirementService.getRequirementById(id);
	}

//	GET http://localhost:8080/api/requirements/company/Infosys
	@GetMapping("/company/{name}")
	public List<Requirement> getByCompany(@PathVariable String name) {
		return requirementService.getRequirementByCompanyName(name);
	}

//	GET http://localhost:8080/api/requirements/deal/B001
	@GetMapping("/deal/{code}")
	public Requirement getByDealCode(@PathVariable String code) {
		return requirementService.getRequirementByBranchDealCode(code);
	}

//	PUT http://localhost:8080/api/requirements/1
	@PutMapping("/{id}")
	public Requirement update(@PathVariable Long id, @RequestBody Requirement requirement) {
		return requirementService.updateRequirement(id, requirement);
	}

//	DELETE http://localhost:8080/api/requirements/1
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		return requirementService.deleteRequirement(id);
	}
}
