package com.edu.hr_Management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.edu.hr_Management.entity.RequirementStudent;
import com.edu.hr_Management.service.RequirementStudentService;

@RestController
@RequestMapping("/mapping")
public class RequirementStudentController {

    @Autowired
    private RequirementStudentService rsService;

    // CREATE / MAP
    @PostMapping("/{reqId}/student/{stdId}")
    public String mapStudent(@PathVariable Long reqId, @PathVariable Long stdId) {
        return rsService.mapStudent(reqId, stdId);
    }

    // GET ALL
    @GetMapping
    public List<RequirementStudent> getAll() {
        return rsService.getAll();
    }

    // GET ONE
    @GetMapping("/{id}")
    public RequirementStudent getOne(@PathVariable Long id) {
        return rsService.getOne(id);
    }

    // UPDATE
    @PutMapping("/{id}/{reqId}/student/{stdId}")
    public String updateMapping(@PathVariable Long id,
                                @PathVariable Long reqId,
                                @PathVariable Long stdId) {

        return rsService.update(id, reqId, stdId);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return rsService.delete(id);
    }
}
