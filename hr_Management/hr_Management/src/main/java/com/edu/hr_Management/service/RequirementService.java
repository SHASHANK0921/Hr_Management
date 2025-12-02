package com.edu.hr_Management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edu.hr_Management.entity.Requirement;
import com.edu.hr_Management.repository.RequirementRepository;

@Service
public class RequirementService {

	@Autowired
	private RequirementRepository requirementRepository;

	// Create
	public Requirement createRequirement(Requirement requirement) {
		return requirementRepository.save(requirement);
	}

	// Get by id
	public Requirement getRequirementById(Long id) {
		return requirementRepository.findById(id).orElse(null);
	}

	// Get all
	public List<Requirement> getAllRequirements() {
		return requirementRepository.findAll();
	}

	// Get by company
	public List<Requirement> getRequirementByCompanyName(String companyName) {
		return requirementRepository.findByCompanyName(companyName).orElse(null);
	}

	// Get by deal code
	public Requirement getRequirementByBranchDealCode(String branchDealCode) {
		return requirementRepository.findByBranchDealCode(branchDealCode).orElse(null);
	}

	// Update
	public Requirement updateRequirement(Long id, Requirement updated) {

		Requirement existing = requirementRepository.findById(id).orElse(null);

		if (existing == null)
			return null;

		existing.setBranchDealCode(updated.getBranchDealCode());
		existing.setCompanyName(updated.getCompanyName());
		existing.setJobTitle(updated.getJobTitle());
		existing.setDesignation(updated.getDesignation());
		existing.setJobLocation(updated.getJobLocation());
		existing.setSkillRequired(updated.getSkillRequired());
		existing.setNoOfVacantPositions(updated.getNoOfVacantPositions());
		existing.setNoOfCandidatesRequired(updated.getNoOfCandidatesRequired());
		existing.setInterviewDate(updated.getInterviewDate());
		existing.setGenderSpecification(updated.getGenderSpecification());
		existing.setModeOfInterview(updated.getModeOfInterview());
		existing.setTenthPercentageMin(updated.getTenthPercentageMin());
		existing.setTwelthPercentageMin(updated.getTwelthPercentageMin());
		existing.setDegreePercentageMin(updated.getDegreePercentageMin());
		existing.setQualificationType(updated.getQualificationType());

		return requirementRepository.save(existing);
	}

	// Delete
	public String deleteRequirement(Long id) {
		if (requirementRepository.existsById(id)) {
			requirementRepository.deleteById(id);
			return "Requirement deleted successfully!";
		}
		return "Requirement not found!";
	}
}
