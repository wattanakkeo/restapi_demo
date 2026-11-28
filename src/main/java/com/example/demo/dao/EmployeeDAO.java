package com.example.demo.dao;

import org.springframework.stereotype.Repository;

import com.example.demo.model.Employee;
import com.example.demo.model.Employees;

// Marks this class as a Spring-managed repository component
@Repository
public class EmployeeDAO {

    // Stores employee data in memory
    private final Employees employees = new Employees();

    // Constructor used to add initial employee data
    public EmployeeDAO() {

        // Adds the first employee
        employees.getEmployeeList()
                .add(new Employee(1, "Prem", "Tiwari", "prem@gmail.com", "swe1"));

        // Adds the second employee
        employees.getEmployeeList()
                .add(new Employee(2, "Vikash", "Kumar", "vikash@gmail.com", "swe1"));

        // Adds the third employee
        employees.getEmployeeList()
                .add(new Employee(3, "Ritesh", "Ojha", "ritesh@gmail.com", "swe3"));
    }

    // Returns all employees
    public Employees getAllEmployees() {
        return employees;
    }

    // Finds an employee using the employee ID
    public Employee getEmployeeById(Integer employee_id) {

        // Searches the employee list for the specified ID
        return employees.getEmployeeList()
                .stream()
                .filter(employee -> employee.getId().equals(employee_id))
                .findFirst()
                .orElse(null);
    }

    // Adds a new employee to the list
    public void addEmployee(Employee employee) {
        employees.getEmployeeList().add(employee);
    }
}