package manager;

import exception.PayrollProcessingException;
import model.Employee;
import model.Payroll;
import model.PayrollStatus;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;

public class PayrollQueueManager {

    private Queue<Employee> payrollQueue;
    private EmployeeManager employeeManager;
    private PayrollManager payrollManager;

    public PayrollQueueManager(
            EmployeeManager employeeManager,
            PayrollManager payrollManager
    ) {
        this.payrollQueue = new ArrayDeque<>();
        this.employeeManager = employeeManager;
        this.payrollManager = payrollManager;
    }

    public synchronized void enqueuePayrollRequest(int employeeId) {

        Employee employee = employeeManager.getEmployeeById(employeeId);

        for (Employee queuedEmployee : payrollQueue) {

            if (queuedEmployee.getEmployeeId() == employeeId) {
                throw new PayrollProcessingException(
                        "Payroll Request Already Exists In Queue"
                );
            }
        }

        payrollQueue.offer(employee);

        System.out.println("Payroll Request Added Successfully");
    }

    public synchronized List<Employee> viewPendingPayrollRequests() {

        return new ArrayList<>(payrollQueue);
    }

    public synchronized void processNextPayrollRequest() {

        Employee employee = payrollQueue.peek();

        if (employee == null) {
            throw new PayrollProcessingException(
                    "No Pending Payroll Requests Available"
            );
        }

        Payroll payroll = payrollManager.generatePayroll(
                employee.getEmployeeId()
        );

        payrollManager.processPayroll(payroll.getPayrollId());

        payrollQueue.poll();

        System.out.println(
                "Payroll Processed Successfully For Employee: "
                        + employee.getName()
        );
    }

    public synchronized void removeCompletedRequests() {

        Iterator<Employee> iterator = payrollQueue.iterator();

        while (iterator.hasNext()) {

            Employee employee = iterator.next();

            Payroll payroll = payrollManager.getLatestPayrollByEmployeeId(
                    employee.getEmployeeId()
            );

            if (payroll != null &&
                    payroll.getStatus() == PayrollStatus.COMPLETED) {

                iterator.remove();
            }
        }

        System.out.println("Completed Payroll Requests Removed");
    }

    public synchronized void displayPayrollQueue() {

        if (payrollQueue.isEmpty()) {
            System.out.println("Payroll Queue Is Empty");
            return;
        }

        for (Employee employee : payrollQueue) {

            System.out.println("----------------------------");
            System.out.println("Employee ID: " + employee.getEmployeeId());
            System.out.println("Employee Name: " + employee.getName());
            System.out.println("Designation: " + employee.getDesignation());
        }

        System.out.println("----------------------------");
    }

    public synchronized int getQueueSize() {
        return payrollQueue.size();
    }

    public synchronized boolean isQueueEmpty() {
        return payrollQueue.isEmpty();
    }
}