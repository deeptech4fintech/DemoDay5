package com.example.simpleapih2.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.simpleapih2.model.Employee;
import com.example.simpleapih2.model.Student;
import com.example.simpleapih2.repository.MainRepository;

@RestController
public class MainController {

    private final MainRepository repo;

    public MainController(MainRepository repo) {
        this.repo = repo;
    }

    // -------- STUDENT APIs --------

    @PostMapping("/students")
    public String addStudent(@RequestBody Student student) {
        repo.saveStudent(student);
        return "Student saved successfully";
    }

    @GetMapping("/students")
    public List<Student> getStudents() {
        return repo.getAllStudents();
    }

    // -------- EMPLOYEE APIs --------

    @PostMapping("/employees")
    public String addEmployee(@RequestBody Employee employee) {
        repo.saveEmployee(employee);
        return "Employee saved successfully";
    }

    @GetMapping("/employees")
    public List<Employee> getEmployees() {
        return repo.getAllEmployees();
    }
}
