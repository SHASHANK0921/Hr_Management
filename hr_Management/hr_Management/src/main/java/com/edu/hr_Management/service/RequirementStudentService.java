package com.edu.hr_Management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edu.hr_Management.entity.Requirement;
import com.edu.hr_Management.entity.RequirementStudent;
import com.edu.hr_Management.entity.Student;
import com.edu.hr_Management.repository.RequirementRepository;
import com.edu.hr_Management.repository.RequirementStudentRepository;
import com.edu.hr_Management.repository.StudentRepository;

@Service
public class RequirementStudentService {

    @Autowired
    private RequirementRepository requirementRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RequirementStudentRepository rsRepository;

    // CREATE / MAP
    public String mapStudent(Long reqId, Long stdId) {

        Requirement req = requirementRepository.findById(reqId).orElse(null);
        Student s = studentRepository.findById(stdId).orElse(null);

        if (req != null && s != null) {

            RequirementStudent rs = new RequirementStudent();
            rs.setStudent(s);
            rs.setRequirement(req);

            rsRepository.save(rs);

            return "Mapped";
        }

        return "data not found";
    }

    // READ ALL
    public List<RequirementStudent> getAll() {
        return rsRepository.findAll();
    }

    // READ ONE
    public RequirementStudent getOne(Long id) {
        return rsRepository.findById(id).orElse(null);
    }

    // UPDATE (CHANGE STUDENT OR REQUIREMENT)
    public String update(Long id, Long reqId, Long stdId) {

        RequirementStudent rs = rsRepository.findById(id).orElse(null);

        if (rs != null) {
            Requirement req = requirementRepository.findById(reqId).orElse(null);
            Student s = studentRepository.findById(stdId).orElse(null);

            if (req != null && s != null) {
                rs.setStudent(s);
                rs.setRequirement(req);
                rsRepository.save(rs);

                return "Updated";
            }
        }

        return "data not found";
    }

    // DELETE
    public String delete(Long id) {

        if (rsRepository.existsById(id)) {
            rsRepository.deleteById(id);
            return "Deleted";
        }

        return "not found";
    }
}
