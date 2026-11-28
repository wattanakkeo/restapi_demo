package com.example.demo.model;

public class Employee {
    private Integer employee_id;
    private String first_name;
    private String last_name;
    private String email;
    private String title;

    // Parameter names match the JSON keys (id, firstName, lastName, ...) so Spring
    // can build an Employee from a POST body. Integer lets "id" be left out.
    public Employee(Integer id, String firstName, String lastName, String email, String title) {
        this.employee_id = id;
        this.first_name = firstName;
        this.last_name = lastName;
        this.email = email;
        this.title = title;
    }

    // Returns the employee ID
    public Integer getId() {
        return employee_id;
    }

    // Sets the employee ID
    public void setId(Integer employee_id) {
        this.employee_id = employee_id;
    }

    // Returns the employee's first name
    public String getFirstName() {
        return first_name;
    }

    // Sets the employee's first name
    public void setFirstName(String first_name) {
        this.first_name = first_name;
    }

    // Returns the employee's last name
    public String getLastName() {
        return last_name;
    }

    // Sets the employee's last name
    public void setLastName(String last_name) {
        this.last_name = last_name;
    }

    // Returns the employee's email
    public String getEmail() {
        return email;
    }

    // Sets the employee's email
    public void setEmail(String email) {
        this.email = email;
    }

    // Returns the employee's title
    public String getTitle() {
        return title;
    }

    // Sets the employee's title
    public void setTitle(String title) {
        this.title = title;
    }

    // Returns employee details as a string
    @Override
    public String toString() {
        return "Employee [id=" + employee_id
                + ", firstName=" + first_name
                + ", lastName=" + last_name
                + ", email=" + email 
                + ", title=" + title
                + "]";
    }
}
