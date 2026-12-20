package model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public abstract class Employee {

    private int employeeId;
    private String name;
    private int age;
    private String email;
    private String contactNumber;
    private String designation;
    private LocalDate joiningDate;
    private boolean status;
    private Department department;
    private Set<String> skills;

    public Employee(int employeeId, String name, int age, String email,
                    String contactNumber, String designation,
                    LocalDate joiningDate, boolean status,
                    Department department) {

        if (employeeId <= 0) {
            throw new IllegalArgumentException("Employee ID must be positive");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Employee name is required");
        }
        if (age <= 0) {
            throw new IllegalArgumentException("Employee age must be positive");
        }
        if (email == null || email.isBlank()
                || contactNumber == null || contactNumber.isBlank()
                || designation == null || designation.isBlank()
                || joiningDate == null) {
            throw new IllegalArgumentException("Employee contact, designation and joining date are required");
        }

        if (employeeId <= 0) {
            throw new IllegalArgumentException("Employee ID must be positive");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Employee name is required");
        }
        if (age <= 0) {
            throw new IllegalArgumentException("Employee age must be positive");
        }
        if (email == null || email.isBlank()
                || contactNumber == null || contactNumber.isBlank()
                || designation == null || designation.isBlank()
                || joiningDate == null) {
            throw new IllegalArgumentException("Employee contact, designation and joining date are required");
        }

        this.employeeId = employeeId;
        this.name = name;
        this.age = age;
        this.email = email;
        this.contactNumber = contactNumber;
        this.designation = designation;
        this.joiningDate = joiningDate;
        this.status = status;
        this.department = department;
        this.skills = new HashSet<>();
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public synchronized Set<String> getSkills() {
        return new HashSet<>(skills);
    }

    public synchronized void addSkill(String skill) {
        skills.add(skill);
    }

    public synchronized void removeSkill(String skill) {
        skills.remove(skill);
    }

    public abstract BigDecimal salaryCalculation();

    public void displayEmployeeDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Email: " + email);
        System.out.println("Contact Number: " + contactNumber);
        System.out.println("Designation: " + designation);
        System.out.println("Joining Date: " + joiningDate);
        System.out.println("Active Status: " + status);
        System.out.println("Department: " +
                (department != null ? department.getDepartmentName() : "Not Assigned"));
        System.out.println("Skills: " + skills);
    }
}