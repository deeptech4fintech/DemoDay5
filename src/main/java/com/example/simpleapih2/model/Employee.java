package com.example.simpleapih2.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {

    @Id
    private Integer ID;
    private String Employeename;
    private Double Salary;

    public Employee() {}

    public Integer getID() { return ID; }
    public void setID(Integer iD) { ID = iD; }

    public String getEmployeename() { return Employeename; }
    public void setEmployeename(String employeename) {
        Employeename = employeename;
    }

    public Double getSalary() { return Salary; }
    public void setSalary(Double salary) { Salary = salary; }
}