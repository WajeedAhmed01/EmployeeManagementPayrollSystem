package manager;

import model.Employee;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class ReportManager {

    private EmployeeManager employeeManager;

    public ReportManager(EmployeeManager employeeManager) {
        this.employeeManager = employeeManager;
    }

    public Map<Integer, Employee> generateEmployeeReportInInsertionOrder() {

        Map<Integer, Employee> employeeReport = new LinkedHashMap<>();

        for (Employee employee : employeeManager.getAllEmployees()) {
            employeeReport.put(employee.getEmployeeId(), employee);
        }

        return employeeReport;
    }

    public Map<Integer, Employee> generateEmployeeReportSortedById() {

        Map<Integer, Employee> employeeReport = new TreeMap<>();

        for (Employee employee : employeeManager.getAllEmployees()) {
            employeeReport.put(employee.getEmployeeId(), employee);
        }

        return employeeReport;
    }

    public void displayEmployeeReportInInsertionOrder() {

        Map<Integer, Employee> employeeReport =
                generateEmployeeReportInInsertionOrder();

        System.out.println("Employee Report - Insertion Order");

        for (Employee employee : employeeReport.values()) {
            employee.displayEmployeeDetails();
            System.out.println("----------------------------");
        }
    }

    public void displayEmployeeReportSortedById() {

        Map<Integer, Employee> employeeReport =
                generateEmployeeReportSortedById();

        System.out.println("Employee Report - Sorted By Employee ID");

        for (Employee employee : employeeReport.values()) {
            employee.displayEmployeeDetails();
            System.out.println("----------------------------");
        }
    }
}