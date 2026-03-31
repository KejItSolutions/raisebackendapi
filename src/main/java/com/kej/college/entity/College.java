package com.kej.college.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class College {

    @Id @GeneratedValue
    private Long id;

    private String collegeName;
    private String collegeCode;
    private String universityAffiliated;
    private Integer yearEstablished;
    private String accreditation;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id")
    private CollegeAddress collegeAddress;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "collegeContactPerson_id")
    private CollegeContactPerson collegeContactPerson;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "admin_id")
    private CollegeAdmin collegeAdmin;
    @ManyToOne
    @JoinColumn(name = "acadamic_id")
    private AcadamicDetails acadamicDetails;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "collegeSystemSettings_id")
    private CollegeSystemSettings collegeSystemSettings;
    @ManyToOne
    @JoinColumn(name = "created_by")
    private User kejAdmin;

    @OneToMany(mappedBy = "college")
    private List<User> users;

    @OneToMany(mappedBy = "college")
    private List<Student> students;
    
}