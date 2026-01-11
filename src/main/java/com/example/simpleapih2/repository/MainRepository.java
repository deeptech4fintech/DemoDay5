package com.example.simpleapih2.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.simpleapih2.model.Employee;
import com.example.simpleapih2.model.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Repository
@Transactional
public class MainRepository {

    @PersistenceContext
    private EntityManager em;

    // Student methods
    public void saveStudent(Student student) {
        em.persist(student);
    }

    public List<Student> getAllStudents() {
        return em.createQuery("from Student", Student.class)
                 .getResultList();
    }

    // Employee methods
    public void saveEmployee(Employee employee) {
        em.persist(employee);
    }

    public List<Employee> getAllEmployees() {
        return em.createQuery("from Employee", Employee.class)
                 .getResultList();
    }
}