package manager;

import exception.DuplicateDepartmentException;
import exception.DepartmentNotFoundException;
import model.Department;
import model.Employee;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DepartmentManager {

    private final Map<Integer, Department> departmentMap;
    private final EmployeeManager employeeManager;

    public DepartmentManager(EmployeeManager employeeManager) {
        this.departmentMap = new HashMap<>();
        this.employeeManager = employeeManager;
    }

    public synchronized void addDepartment(Department department) {
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null");
        }
        if (departmentMap.containsKey(department.getDepartmentId())) {
            throw new DuplicateDepartmentException("Department ID Already Exists");
        }
        departmentMap.put(department.getDepartmentId(), department);
        System.out.println("Department Added Successfully");
    }

    public synchronized Department getDepartmentById(int departmentId) {
        Department department = departmentMap.get(departmentId);
        if (department == null) {
            throw new DepartmentNotFoundException("Department Does Not Exist: " + departmentId);
        }
        return department;
    }

    public synchronized void updateDepartment(Department department) {
        Department existing = getDepartmentById(department.getDepartmentId());
        existing.setDepartmentName(department.getDepartmentName());
        existing.setDepartmentHead(department.getDepartmentHead());
        existing.setLocation(department.getLocation());
        existing.setDescription(department.getDescription());
        System.out.println("Department Updated Successfully");
    }

    public synchronized void removeDepartment(int departmentId) {
        Department department = getDepartmentById(departmentId);
        for (Employee employee : department.getEmployees()) {
            employee.setDepartment(null);
            department.removeEmployee(employee.getEmployeeId());
        }
        departmentMap.remove(departmentId);
        System.out.println("Department Removed Successfully");
    }

    public synchronized void assignEmployeeToDepartment(int employeeId, int departmentId) {
        Employee employee = employeeManager.getEmployeeById(employeeId);
        Department targetDepartment = getDepartmentById(departmentId);
        Department currentDepartment = employee.getDepartment();
        if (currentDepartment == targetDepartment) {
            return;
        }
        if (currentDepartment != null) {
            currentDepartment.removeEmployee(employeeId);
        }
        if (targetDepartment.getEmployees().stream()
                .noneMatch(existing -> existing.getEmployeeId() == employeeId)) {
            targetDepartment.addEmployee(employee);
        }
        employee.setDepartment(targetDepartment);
        System.out.println("Employee Assigned Successfully");
    }

    public synchronized List<Employee> getDepartmentEmployees(int departmentId) {
        return getDepartmentById(departmentId).getEmployees();
    }

    public synchronized List<Department> searchDepartmentByName(String departmentName) {
        List<Department> matches = new ArrayList<>();
        for (Department department : departmentMap.values()) {
            if (department.getDepartmentName().equalsIgnoreCase(departmentName)) {
                matches.add(department);
            }
        }
        return matches;
    }

    public synchronized Map<Integer, Department> getAllDepartments() {
        return new HashMap<>(departmentMap);
    }

    public synchronized int getDepartmentCount() {
        return departmentMap.size();
    }

    public synchronized void displayAllDepartments() {
        for (Department department : departmentMap.values()) {
            department.displayDepartmentDetails();
        }
    }

    public synchronized void displayDepartmentEmployees(int departmentId) {
        getDepartmentById(departmentId).displayDepartmentDetails();
    }
}
