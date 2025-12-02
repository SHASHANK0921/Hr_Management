package com.edu.hr_Management.entity;

import jakarta.persistence.*;

@Entity
public class RequirementStudent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rs_id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "std_id")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "req_id")
    private Requirement requirement;   // <- name is 'requirement'

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Requirement getRequirement() {
        return requirement;
    }

    public void setRequirement(Requirement requirement) {
        this.requirement = requirement;
    }
}
