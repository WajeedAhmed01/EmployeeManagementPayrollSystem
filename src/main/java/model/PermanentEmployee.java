package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PermanentEmployee extends Employee
{
    private BigDecimal basicSalary;
    private BigDecimal hra;
    private BigDecimal da;
    private BigDecimal allowances;
    private BigDecimal deductions;

    public PermanentEmployee(int employeeId, String name, int age, String email, String contactNumber, String designation, LocalDate joiningDate, boolean status, Department department, BigDecimal basicSalary,
                             BigDecimal hra, BigDecimal da, BigDecimal allowances, BigDecimal deductions) {
        super(employeeId, name, age, email, contactNumber, designation, joiningDate, status, department);
        if (basicSalary == null || hra == null || da == null
                || allowances == null || deductions == null
                || basicSalary.signum() < 0 || hra.signum() < 0 || da.signum() < 0
                || allowances.signum() < 0 || deductions.signum() < 0) {
            throw new IllegalArgumentException("Salary components must be non-null and non-negative");
        }
        this.basicSalary = basicSalary;
        this.hra = hra;
        this.da = da;
        this.allowances = allowances;
        this.deductions = deductions;
    }

    @Override
    public BigDecimal salaryCalculation() {

        BigDecimal grossSalary = basicSalary
                .add(hra)
                .add(da)
                .add(allowances);

        BigDecimal netSalary = grossSalary.subtract(deductions);

        return netSalary;
    }

    public BigDecimal getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(BigDecimal basicSalary) {
        this.basicSalary = basicSalary;
    }

    public BigDecimal getHra() {
        return hra;
    }

    public void setHra(BigDecimal hra) {
        this.hra = hra;
    }

    public BigDecimal getDa() {
        return da;
    }

    public void setDa(BigDecimal da) {
        this.da = da;
    }

    public BigDecimal getAllowances() {
        return allowances;
    }

    public void setAllowances(BigDecimal allowances) {
        this.allowances = allowances;
    }

    public BigDecimal getDeductions() {
        return deductions;
    }

    public void setDeductions(BigDecimal deductions) {
        this.deductions = deductions;
    }
    @Override
    public void displayEmployeeDetails() {

        super.displayEmployeeDetails();

        System.out.println("Employee Type: Permanent Employee");
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("HRA: " + hra);
        System.out.println("DA: " + da);
        System.out.println("Allowances: " + allowances);
        System.out.println("Deductions: " + deductions);
        System.out.println("Net Salary: " + salaryCalculation());
    }
}
