package com.edu.hr_Management.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.edu.hr_Management.entity.Requirement;

public interface RequirementRepository extends JpaRepository<Requirement, Long> {

	Optional<Requirement> findByBranchDealCode(String branchDealCode);

	Optional<List<Requirement>> findByCompanyName(String companyName);
}
