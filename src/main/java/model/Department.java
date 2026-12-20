
package model;

import exception.DuplicateEmployeeException;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Department {

    private int departmentId;
    private String departmentName;
    private String description;
    private String departmentHead;
    private String location;
    private List<Employee> employees;

    public Department(int departmentId, String departmentName, String description) {
        this(departmentId, departmentName, "Not Assigned", "Not Specified");
        this.description = description;
    }

    public Department(int departmentId, String departmentName,
                      String departmentHead, String location) {
        if (departmentId <= 0) {
            throw new IllegalArgumentException("Department ID must be positive");
        }
        if (departmentName == null || departmentName.isBlank()) {
            throw new IllegalArgumentException("Department name is required");
        }
        if (departmentHead == null || departmentHead.isBlank()
                || location == null || location.isBlank()) {
            throw new IllegalArgumentException("Department head and location are required");
        }
        if (departmentId <= 0) {
            throw new IllegalArgumentException("Department ID must be positive");
        }
        if (departmentName == null || departmentName.isBlank()) {
            throw new IllegalArgumentException("Department name is required");
        }
        if (departmentHead == null || departmentHead.isBlank()
                || location == null || location.isBlank()) {
            throw new IllegalArgumentException("Department head and location are required");
        }
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.departmentHead = departmentHead;
        this.location = location;
        this.description = "";
        this.employees = new ArrayList<>();
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDepartmentHead() {
        return departmentHead;
    }

    public void setDepartmentHead(String departmentHead) {
        this.departmentHead = departmentHead;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public synchronized List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    public synchronized void addEmployee(Employee employee) {
        checkDuplicateEmployeeId(employee.getEmployeeId());
        employees.add(employee);
    }

    public synchronized void removeEmployee(int employeeId) {

        Iterator<Employee> iterator = employees.iterator();

        while (iterator.hasNext()) {

            Employee employee = iterator.next();

            if (employee.getEmployeeId() == employeeId) {
                iterator.remove();
                System.out.println("Employee removed successfully");
                return;
            }
        }
    }

    private void checkDuplicateEmployeeId(int employeeId) {

        for (Employee employee : employees) {

            if (employee.getEmployeeId() == employeeId) {
                throw new DuplicateEmployeeException(
                        "Employee ID already exists"
                );
            }
        }
    }

    public synchronized int getEmployeeCount() {
        return employees.size();
    }

    public void displayDepartmentDetails() {

        System.out.println("Department ID: " + departmentId);
        System.out.println("Department Name: " + departmentName);
        System.out.println("Department Head: " + departmentHead);
        System.out.println("Location: " + location);
        if (description != null && !description.isBlank()) {
            System.out.println("Description: " + description);
        }
        System.out.println("Total Employees: " + employees.size());

        System.out.println("\nEmployees in this Department:");

        for (Employee employee : employees) {

            System.out.println("-------------------------");
            System.out.println("Employee ID: " + employee.getEmployeeId());
            System.out.println("Employee Name: " + employee.getName());
            System.out.println("Designation: " + employee.getDesignation());
            System.out.println("Employee Type: " +
                    employee.getClass().getSimpleName());
        }
    }
}
