package com.ems.entity;

import javax.persistence.*;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int eid;

    private String empName;

    @ManyToOne
    @JoinColumn(name = "dept_id")
    private Department department;

    // Getters and Setters
    public int getEid() { return eid; }
    public void setEid(int eid) { this.eid = eid; }

    public String getEmpName() { return empName; }
    public void setEmpName(String empName) { this.empName = empName; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
}