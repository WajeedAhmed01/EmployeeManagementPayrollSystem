package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PayrollResult {

    private int payrollId;
    private int employeeId;
    private String employeeName;
    private BigDecimal grossSalary;
    private BigDecimal netSalary;
    private PayrollStatus status;
    private LocalDate processingDate;
    private String message;

    public PayrollResult(int payrollId, int employeeId, String employeeName,
                         BigDecimal grossSalary, BigDecimal netSalary,
                         PayrollStatus status, LocalDate processingDate,
                         String message) {

        this.payrollId = payrollId;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.grossSalary = grossSalary;
        this.netSalary = netSalary;
        this.status = status;
        this.processingDate = processingDate;
        this.message = message;
    }

    public int getPayrollId() {
        return payrollId;
    }

    public void setPayrollId(int payrollId) {
        this.payrollId = payrollId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public BigDecimal getGrossSalary() {
        return grossSalary;
    }

    public void setGrossSalary(BigDecimal grossSalary) {
        this.grossSalary = grossSalary;
    }

    public BigDecimal getNetSalary() {
        return netSalary;
    }

    public void setNetSalary(BigDecimal netSalary) {
        this.netSalary = netSalary;
    }

    public PayrollStatus getStatus() {
        return status;
    }

    public void setStatus(PayrollStatus status) {
        this.status = status;
    }

    public LocalDate getProcessingDate() {
        return processingDate;
    }

    public void setProcessingDate(LocalDate processingDate) {
        this.processingDate = processingDate;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void displayPayrollResult() {

        System.out.println("Payroll ID: " + payrollId);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("Net Salary: " + netSalary);
        System.out.println("Status: " + status);
        System.out.println("Processing Date: " + processingDate);
        System.out.println("Message: " + message);
    }
}