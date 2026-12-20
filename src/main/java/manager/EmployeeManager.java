package manager;

import exception.DuplicateEmployeeException;
import exception.EmployeeNotFoundException;
import model.Employee;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class EmployeeManager {

    private final List<Employee> employees;
    private final Map<Integer, Employee> employeeMap;

    public EmployeeManager() {
        this.employees = new ArrayList<>();
        this.employeeMap = new HashMap<>();
    }

    public synchronized void addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }
        if (employeeMap.containsKey(employee.getEmployeeId())) {
            throw new DuplicateEmployeeException("Employee ID Already Exists");
        }
        employees.add(employee);
        employeeMap.put(employee.getEmployeeId(), employee);
        System.out.println("Employee Added Successfully");
    }

    public synchronized Employee getEmployeeById(int employeeId) {
        Employee employee = employeeMap.get(employeeId);
        if (employee == null) {
            throw new EmployeeNotFoundException("Employee Does Not Exist: " + employeeId);
        }
        return employee;
    }

    public synchronized void removeEmployee(int employeeId) {
        Employee employee = getEmployeeById(employeeId);
        if (employee.getDepartment() != null) {
            employee.getDepartment().removeEmployee(employeeId);
            employee.setDepartment(null);
        }
        employees.remove(employee);
        employeeMap.remove(employeeId);
        System.out.println("Employee Removed Successfully");
    }

    public synchronized List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    public synchronized int getEmployeeCount() {
        return employees.size();
    }

    public synchronized void updateEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }
        int employeeId = employee.getEmployeeId();
        Employee existingEmployee = employeeMap.get(employeeId);
        if (existingEmployee == null) {
            throw new EmployeeNotFoundException("Employee Does Not Exist: " + employeeId);
        }
        int index = employees.indexOf(existingEmployee);
        if (existingEmployee.getDepartment() != null
                && existingEmployee.getDepartment() != employee.getDepartment()) {
            existingEmployee.getDepartment().removeEmployee(employeeId);
        }
        employees.set(index, employee);
        employeeMap.put(employeeId, employee);
        if (employee.getDepartment() != null
                && !employee.getDepartment().getEmployees().stream()
                .anyMatch(e -> e.getEmployeeId() == employeeId)) {
            employee.getDepartment().addEmployee(employee);
        }
    }

    public synchronized List<Employee> getEmployeesByDepartment(String departmentName) {
        List<Employee> result = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getDepartment() != null
                    && employee.getDepartment().getDepartmentName().equalsIgnoreCase(departmentName)) {
                result.add(employee);
            }
        }
        return result;
    }

    public synchronized Map<String, List<Employee>> getEmployeesGroupedByDepartment() {
        Map<String, List<Employee>> groupedEmployees = new LinkedHashMap<>();
        for (Employee employee : employees) {
            String departmentName = employee.getDepartment() == null
                    ? "Unassigned"
                    : employee.getDepartment().getDepartmentName();
            groupedEmployees.computeIfAbsent(departmentName, key -> new ArrayList<>())
                    .add(employee);
        }
        return groupedEmployees;
    }

    public synchronized boolean isEmployeeExists(int employeeId) {
        return employeeMap.containsKey(employeeId);
    }

    public synchronized void displayAllEmployees() {
        for (Employee employee : employees) {
            employee.displayEmployeeDetails();
            System.out.println("----------------------------");
        }
    }

    public synchronized List<Employee> searchEmployeesByName(String name) {
        List<Employee> result = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getName().equalsIgnoreCase(name)) {
                result.add(employee);
            }
        }
        return result;
    }

    public synchronized void activateEmployee(int employeeId) {
        getEmployeeById(employeeId).setStatus(true);
        System.out.println("Employee Activated Successfully");
    }

    public synchronized void deactivateEmployee(int employeeId) {
        getEmployeeById(employeeId).setStatus(false);
        System.out.println("Employee Deactivated Successfully");
    }

    public synchronized void addSkill(int employeeId, String skill) {
        getEmployeeById(employeeId).addSkill(skill);
        System.out.println("Skill Added Successfully");
    }

    public synchronized void removeSkill(int employeeId, String skill) {
        getEmployeeById(employeeId).removeSkill(skill);
        System.out.println("Skill Removed Successfully");
    }

    public synchronized Set<String> getEmployeeSkills(int employeeId) {
        return getEmployeeById(employeeId).getSkills();
    }

    public synchronized List<Employee> searchEmployeesBySkill(String skill) {
        List<Employee> result = new ArrayList<>();
        for (Employee employee : employees) {
            if (employee.getSkills().contains(skill)) {
                result.add(employee);
            }
        }
        return result;
    }
}
