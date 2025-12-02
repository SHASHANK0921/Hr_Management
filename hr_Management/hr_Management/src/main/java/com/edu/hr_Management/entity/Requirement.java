package com.edu.hr_Management.entity;

import java.time.LocalDate;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Requirement {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String branchDealCode;
	private String companyName;
	private String jobTitle;
	private String designation;
	private String jobLocation;
	private String skillRequired;

	private String noOfVacantPositions;
	private String noOfCandidatesRequired;

	private LocalDate interviewDate;

	private String genderSpecification;
	private String modeOfInterview;

	private Double tenthPercentageMin;
	private Double twelthPercentageMin;
	private Double degreePercentageMin;
	private String qualificationType;
	
	@OneToMany(cascade = CascadeType.ALL,mappedBy="requirement")
	private Set<RequirementStudent>mappedStudents;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getBranchDealCode() {
		return branchDealCode;
	}

	public void setBranchDealCode(String branchDealCode) {
		this.branchDealCode = branchDealCode;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getJobTitle() {
		return jobTitle;
	}

	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getJobLocation() {
		return jobLocation;
	}

	public void setJobLocation(String jobLocation) {
		this.jobLocation = jobLocation;
	}

	public String getSkillRequired() {
		return skillRequired;
	}

	public void setSkillRequired(String skillRequired) {
		this.skillRequired = skillRequired;
	}

	public String getNoOfVacantPositions() {
		return noOfVacantPositions;
	}

	public void setNoOfVacantPositions(String noOfVacantPositions) {
		this.noOfVacantPositions = noOfVacantPositions;
	}

	public String getNoOfCandidatesRequired() {
		return noOfCandidatesRequired;
	}

	public void setNoOfCandidatesRequired(String noOfCandidatesRequired) {
		this.noOfCandidatesRequired = noOfCandidatesRequired;
	}

	public LocalDate getInterviewDate() {
		return interviewDate;
	}

	public void setInterviewDate(LocalDate interviewDate) {
		this.interviewDate = interviewDate;
	}

	public String getGenderSpecification() {
		return genderSpecification;
	}

	public void setGenderSpecification(String genderSpecification) {
		this.genderSpecification = genderSpecification;
	}

	public String getModeOfInterview() {
		return modeOfInterview;
	}

	public void setModeOfInterview(String modeOfInterview) {
		this.modeOfInterview = modeOfInterview;
	}

	public Double getTenthPercentageMin() {
		return tenthPercentageMin;
	}

	public void setTenthPercentageMin(Double tenthPercentageMin) {
		this.tenthPercentageMin = tenthPercentageMin;
	}

	public Double getTwelthPercentageMin() {
		return twelthPercentageMin;
	}

	public void setTwelthPercentageMin(Double twelthPercentageMin) {
		this.twelthPercentageMin = twelthPercentageMin;
	}

	public Double getDegreePercentageMin() {
		return degreePercentageMin;
	}

	public void setDegreePercentageMin(Double degreePercentageMin) {
		this.degreePercentageMin = degreePercentageMin;
	}

	public String getQualificationType() {
		return qualificationType;
	}

	public void setQualificationType(String qualificationType) {
		this.qualificationType = qualificationType;
	}

	public Set<RequirementStudent> getMappedStudents() {
		return mappedStudents;
	}

	public void setMappedStudents(Set<RequirementStudent> mappedStudents) {
		this.mappedStudents = mappedStudents;
	}

	
}