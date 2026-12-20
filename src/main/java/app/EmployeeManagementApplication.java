
package app;

import manager.EmployeeManager;
import manager.DepartmentManager;
import manager.PayrollManager;
import manager.PayrollQueueManager;
import manager.ReportManager;

import model.Employee;
import model.Department;
import model.PermanentEmployee;
import model.ContractEmployee;
import model.Intern;
import model.Payroll;
import model.PayrollResult;
import util.InputValidator;
import util.InputValidator;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class EmployeeManagementApplication {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ExecutorService executorService =
                Executors.newFixedThreadPool(3);

        EmployeeManager employeeManager = new EmployeeManager();

        DepartmentManager departmentManager =
                new DepartmentManager(employeeManager);

        PayrollManager payrollManager =
                new PayrollManager(employeeManager, executorService);

        PayrollQueueManager payrollQueueManager =
                new PayrollQueueManager(employeeManager, payrollManager);

        ReportManager reportManager =
                new ReportManager(employeeManager);

        try {

            while (true) {

                System.out.println("\n===== EMPLOYEE MANAGEMENT AND PAYROLL SYSTEM =====");
                System.out.println("1. Add Department");
                System.out.println("2. Display Departments");
                System.out.println("3. Add Permanent Employee");
                System.out.println("4. Add Contract Employee");
                System.out.println("5. Add Intern");
                System.out.println("6. Display All Employees");
                System.out.println("7. Search Employee By ID");
                System.out.println("8. Search Employee By Name");
                System.out.println("9. Update Employee");
                System.out.println("10. Remove Employee");
                System.out.println("11. Activate Employee");
                System.out.println("12. Deactivate Employee");
                System.out.println("13. Assign Employee To Department");
                System.out.println("14. Display Department Employees");
                System.out.println("15. Add Employee Skill");
                System.out.println("16. Remove Employee Skill");
                System.out.println("17. Display Employee Skills");
                System.out.println("18. Search Employees By Skill");
                System.out.println("19. Generate Payroll");
                System.out.println("20. Process Payroll Asynchronously");
                System.out.println("21. Display Payroll");
                System.out.println("22. Display Payroll History");
                System.out.println("23. Enqueue Payroll Request");
                System.out.println("24. View Pending Payroll Requests");
                System.out.println("25. Process Next Payroll Request");
                System.out.println("26. Remove Completed Requests");
                System.out.println("27. Display Payroll Queue");
                System.out.println("28. Employee Report In Insertion Order");
                System.out.println("29. Employee Report Sorted By ID");
                System.out.println("30. Exit");
                System.out.println("31. Process Bulk Payroll");
                System.out.println("32. Search Department By Name");
                System.out.println("33. Update Department");
                System.out.println("34. Remove Department");

                System.out.print("Enter Your Choice: ");
                int choice = InputValidator.readInt(scanner);

                try {
                    switch (choice) {

                    case 1: {

                        System.out.print("Enter Department ID: ");
                        int departmentId = InputValidator.readInt(scanner);
                        scanner.nextLine();

                        System.out.print("Enter Department Name: ");
                        String departmentName = scanner.nextLine();

                        System.out.print("Enter Department Head: ");
                        String departmentHead = scanner.nextLine();

                        System.out.print("Enter Department Location: ");
                        String location = scanner.nextLine();

                        Department department = new Department(
                                departmentId,
                                departmentName,
                                departmentHead,
                                location
                        );

                        departmentManager.addDepartment(department);

                        break;
                    }

                    case 2:
                        departmentManager.displayAllDepartments();
                        break;

                    case 3: {

                        System.out.print("Enter Employee ID: ");
                        int id = InputValidator.readInt(scanner);
                        scanner.nextLine();

                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter Age: ");
                        int age = InputValidator.readInt(scanner);
                        scanner.nextLine();

                        System.out.print("Enter Email: ");
                        String email = scanner.nextLine();

                        System.out.print("Enter Contact Number: ");
                        String contact = scanner.nextLine();

                        System.out.print("Enter Designation: ");
                        String designation = scanner.nextLine();

                        System.out.print("Enter Department ID (0 for none): ");
                        int deptId = InputValidator.readInt(scanner);

                        Department dept = deptId == 0
                                ? null
                                : departmentManager.getDepartmentById(deptId);

                        System.out.print("Enter Basic Salary: ");
                        BigDecimal basic = InputValidator.readBigDecimal(scanner);

                        System.out.print("Enter HRA: ");
                        BigDecimal hra = InputValidator.readBigDecimal(scanner);

                        System.out.print("Enter DA: ");
                        BigDecimal da = InputValidator.readBigDecimal(scanner);

                        System.out.print("Enter Allowances: ");
                        BigDecimal allowances = InputValidator.readBigDecimal(scanner);

                        System.out.print("Enter Deductions: ");
                        BigDecimal deductions = InputValidator.readBigDecimal(scanner);

                        PermanentEmployee employee = new PermanentEmployee(
                                id, name, age, email, contact, designation,
                                LocalDate.now(), true, dept,
                                basic, hra, da, allowances, deductions
                        );

                        employeeManager.addEmployee(employee);

                        if (dept != null) {
                            dept.addEmployee(employee);
                        }

                        System.out.println("Permanent Employee Added Successfully");

                        break;
                    }

                    case 4: {

                        System.out.print("Enter Employee ID: ");
                        int id = InputValidator.readInt(scanner);
                        scanner.nextLine();

                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter Age: ");
                        int age = InputValidator.readInt(scanner);
                        scanner.nextLine();

                        System.out.print("Enter Email: ");
                        String email = scanner.nextLine();

                        System.out.print("Enter Contact Number: ");
                        String contact = scanner.nextLine();

                        System.out.print("Enter Designation: ");
                        String designation = scanner.nextLine();

                        System.out.print("Enter Department ID (0 for none): ");
                        int deptId = InputValidator.readInt(scanner);

                        Department dept = deptId == 0
                                ? null
                                : departmentManager.getDepartmentById(deptId);

                        System.out.print("Enter Hourly Rate: ");
                        BigDecimal hourlyRate = InputValidator.readBigDecimal(scanner);

                        System.out.print("Enter Hours Worked: ");
                        int hoursWorked = InputValidator.readInt(scanner);

                        ContractEmployee employee = new ContractEmployee(
                                id, name, age, email, contact, designation,
                                LocalDate.now(), true, dept,
                                hourlyRate, hoursWorked
                        );

                        employeeManager.addEmployee(employee);

                        if (dept != null) {
                            dept.addEmployee(employee);
                        }

                        System.out.println("Contract Employee Added Successfully");

                        break;
                    }

                    case 5: {

                        System.out.print("Enter Employee ID: ");
                        int id = InputValidator.readInt(scanner);
                        scanner.nextLine();

                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter Age: ");
                        int age = InputValidator.readInt(scanner);
                        scanner.nextLine();

                        System.out.print("Enter Email: ");
                        String email = scanner.nextLine();

                        System.out.print("Enter Contact Number: ");
                        String contact = scanner.nextLine();

                        System.out.print("Enter Designation: ");
                        String designation = scanner.nextLine();

                        System.out.print("Enter Department ID (0 for none): ");
                        int deptId = InputValidator.readInt(scanner);

                        Department dept = deptId == 0
                                ? null
                                : departmentManager.getDepartmentById(deptId);

                        System.out.print("Enter Monthly Stipend: ");
                        BigDecimal stipend = InputValidator.readBigDecimal(scanner);

                        System.out.print("Enter Monthly Allowance: ");
                        BigDecimal allowance = InputValidator.readBigDecimal(scanner);

                        System.out.print("Enter Internship Duration Months: ");
                        int duration = InputValidator.readInt(scanner);

                        System.out.print("Enter Months Worked: ");
                        int monthsWorked = InputValidator.readInt(scanner);

                        Intern employee = new Intern(
                                id, name, age, email, contact, designation,
                                LocalDate.now(), true, dept,
                                stipend, allowance, duration, monthsWorked
                        );

                        employeeManager.addEmployee(employee);

                        if (dept != null) {
                            dept.addEmployee(employee);
                        }

                        System.out.println("Intern Added Successfully");

                        break;
                    }

                    case 6:
                        employeeManager.displayAllEmployees();
                        break;

                    case 7: {

                        System.out.print("Enter Employee ID: ");
                        int id = InputValidator.readInt(scanner);

                        employeeManager.getEmployeeById(id)
                                .displayEmployeeDetails();

                        break;
                    }

                    case 8: {

                        scanner.nextLine();

                        System.out.print("Enter Employee Name: ");
                        String name = scanner.nextLine();

                        List<Employee> employees =
                                employeeManager.searchEmployeesByName(name);

                        for (Employee employee : employees) {
                            employee.displayEmployeeDetails();
                        }

                        break;
                    }

                    case 9: {
                        System.out.print("Enter Employee ID to update: ");
                        int employeeId = InputValidator.readInt(scanner);
                        scanner.nextLine();

                        Employee employee = employeeManager.getEmployeeById(employeeId);

                        System.out.print("Enter New Name: ");
                        employee.setName(scanner.nextLine());

                        System.out.print("Enter New Age: ");
                        employee.setAge(InputValidator.readInt(scanner));
                        scanner.nextLine();

                        System.out.print("Enter New Email: ");
                        employee.setEmail(scanner.nextLine());

                        System.out.print("Enter New Contact Number: ");
                        employee.setContactNumber(scanner.nextLine());

                        System.out.print("Enter New Designation: ");
                        employee.setDesignation(scanner.nextLine());

                        employeeManager.updateEmployee(employee);
                        System.out.println("Employee Updated Successfully");
                        break;
                    }

                    case 10: {

                        System.out.print("Enter Employee ID: ");
                        int id = InputValidator.readInt(scanner);

                        employeeManager.removeEmployee(id);

                        break;
                    }

                    case 11: {

                        System.out.print("Enter Employee ID: ");
                        employeeManager.activateEmployee(InputValidator.readInt(scanner));

                        break;
                    }

                    case 12: {

                        System.out.print("Enter Employee ID: ");
                        employeeManager.deactivateEmployee(InputValidator.readInt(scanner));

                        break;
                    }

                    case 13: {

                        System.out.print("Enter Employee ID: ");
                        int employeeId = InputValidator.readInt(scanner);

                        System.out.print("Enter Department ID: ");
                        int departmentId = InputValidator.readInt(scanner);

                        departmentManager.assignEmployeeToDepartment(
                                employeeId, departmentId
                        );

                        break;
                    }

                    case 14: {

                        System.out.print("Enter Department ID: ");
                        int departmentId = InputValidator.readInt(scanner);

                        departmentManager.displayDepartmentEmployees(departmentId);

                        break;
                    }

                    case 15: {

                        System.out.print("Enter Employee ID: ");
                        int id = InputValidator.readInt(scanner);
                        scanner.nextLine();

                        System.out.print("Enter Skill: ");
                        String skill = scanner.nextLine();

                        employeeManager.addSkill(id, skill);

                        break;
                    }

                    case 16: {

                        System.out.print("Enter Employee ID: ");
                        int id = InputValidator.readInt(scanner);
                        scanner.nextLine();

                        System.out.print("Enter Skill: ");
                        String skill = scanner.nextLine();

                        employeeManager.removeSkill(id, skill);

                        break;
                    }

                    case 17: {

                        System.out.print("Enter Employee ID: ");
                        int id = InputValidator.readInt(scanner);

                        System.out.println(
                                employeeManager.getEmployeeSkills(id));

                        break;
                    }

                    case 18: {

                        scanner.nextLine();

                        System.out.print("Enter Skill: ");
                        String skill = scanner.nextLine();

                        List<Employee> employees =
                                employeeManager.searchEmployeesBySkill(skill);

                        for (Employee employee : employees) {
                            employee.displayEmployeeDetails();
                        }

                        break;
                    }

                    case 19: {

                        System.out.print("Enter Employee ID: ");
                        int employeeId = InputValidator.readInt(scanner);

                        Payroll payroll =
                                payrollManager.generatePayroll(employeeId);

                        payroll.displayPayrollDetails();

                        break;
                    }

                    case 20: {

                        System.out.print("Enter Payroll ID: ");
                        int payrollId = InputValidator.readInt(scanner);

                        Future<PayrollResult> future =
                                payrollManager.processPayrollAsync(payrollId);

                        System.out.println("Payroll Submitted For Processing");

                        try {
                            PayrollResult result = future.get();
                            result.displayPayrollResult();
                        } catch (Exception exception) {
                            System.out.println("Payroll task failed: " + exception.getMessage());
                        }

                        break;
                    }

                    case 21: {

                        System.out.print("Enter Payroll ID: ");
                        int payrollId = InputValidator.readInt(scanner);

                        payrollManager.displayPayroll(payrollId);

                        break;
                    }

                    case 22:
                        payrollManager.displayPayrollHistory();
                        break;

                    case 23: {

                        System.out.print("Enter Employee ID: ");
                        int employeeId = InputValidator.readInt(scanner);

                        payrollQueueManager.enqueuePayrollRequest(employeeId);

                        break;
                    }

                    case 24:

                        payrollQueueManager.viewPendingPayrollRequests()
                                .forEach(Employee::displayEmployeeDetails);

                        break;

                    case 25:
                        payrollQueueManager.processNextPayrollRequest();
                        break;

                    case 26:
                        payrollQueueManager.removeCompletedRequests();
                        break;

                    case 27:
                        payrollQueueManager.displayPayrollQueue();
                        break;

                    case 28:
                        reportManager.displayEmployeeReportInInsertionOrder();
                        break;

                    case 29:
                        reportManager.displayEmployeeReportSortedById();
                        break;

                    case 30: {

                        System.out.println("Shutting Down Payroll Processing");

                        payrollManager.stopAcceptingPayrollTasks();

                        executorService.shutdown();

                        if (!executorService.awaitTermination(
                                1, TimeUnit.MINUTES)) {

                            executorService.shutdownNow();
                        }

                        System.out.println("Application Closed");

                        return;
                    }

                    case 31: {

                        System.out.print("Enter Number Of Payroll IDs: ");
                        int count = InputValidator.readInt(scanner);

                        List<Integer> payrollIds = new ArrayList<>();

                        for (int i = 0; i < count; i++) {

                            System.out.print("Enter Payroll ID: ");

                            payrollIds.add(InputValidator.readInt(scanner));
                        }

                        List<Future<PayrollResult>> futures =
                                payrollManager.processBulkPayroll(payrollIds);

                        for (Future<PayrollResult> future : futures) {
                            try {
                                PayrollResult result = future.get();
                                result.displayPayrollResult();
                            } catch (Exception exception) {
                                System.out.println("A payroll task failed: " + exception.getMessage());
                            }
                        }

                        break;
                    }


                    case 32: {
                        scanner.nextLine();
                        System.out.print("Enter Department Name: ");
                        String departmentName = scanner.nextLine();
                        List<Department> matches =
                                departmentManager.searchDepartmentByName(departmentName);
                        if (matches.isEmpty()) {
                            System.out.println("No Matching Department Found");
                        } else {
                            for (Department department : matches) {
                                department.displayDepartmentDetails();
                            }
                        }
                        break;
                    }

                    case 33: {
                        System.out.print("Enter Department ID: ");
                        int departmentId = InputValidator.readInt(scanner);
                        scanner.nextLine();
                        System.out.print("Enter New Department Name: ");
                        String departmentName = scanner.nextLine();
                        System.out.print("Enter New Department Head: ");
                        String departmentHead = scanner.nextLine();
                        System.out.print("Enter New Department Location: ");
                        String location = scanner.nextLine();
                        Department updatedDepartment = new Department(
                                departmentId, departmentName, departmentHead, location);
                        departmentManager.updateDepartment(updatedDepartment);
                        break;
                    }

                    case 34: {
                        System.out.print("Enter Department ID: ");
                        int departmentId = InputValidator.readInt(scanner);
                        departmentManager.removeDepartment(departmentId);
                        break;
                    }
                    default:
                        System.out.println("Invalid Choice");
                    }
                } catch (Exception exception) {
                    System.out.println("Operation failed: " + exception.getMessage());
                }
            }

        } catch (Exception exception) {

            System.out.println("Error: " + exception.getMessage());

        } finally {

            payrollManager.stopAcceptingPayrollTasks();

            executorService.shutdown();

            try {

                if (!executorService.awaitTermination(
                        1, TimeUnit.MINUTES)) {

                    executorService.shutdownNow();
                }

            } catch (InterruptedException exception) {

                executorService.shutdownNow();

                Thread.currentThread().interrupt();
            }

            scanner.close();
        }
    }
}
