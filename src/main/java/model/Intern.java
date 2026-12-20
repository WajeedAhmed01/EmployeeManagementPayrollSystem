package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Intern extends Employee {

    private BigDecimal stipend;
    private BigDecimal allowance;
    private int internshipDurationMonths;
    private int monthsWorked;

    public Intern(int employeeId, String name, int age, String email,
                  String contactNumber, String designation,
                  LocalDate joiningDate, boolean status,
                  Department department, BigDecimal stipend,
                  BigDecimal allowance, int internshipDurationMonths,
                  int monthsWorked) {

        super(employeeId, name, age, email, contactNumber, designation,
                joiningDate, status, department);

        if (stipend == null || allowance == null
                || stipend.signum() < 0 || allowance.signum() < 0
                || internshipDurationMonths <= 0
                || monthsWorked < 0 || monthsWorked > internshipDurationMonths) {
            throw new IllegalArgumentException("Intern stipend, allowance and duration values are invalid");
        }
        this.stipend = stipend;
        this.allowance = allowance;
        this.internshipDurationMonths = internshipDurationMonths;
        this.monthsWorked = monthsWorked;
    }

    @Override
    public BigDecimal salaryCalculation() {
        return stipend.add(allowance).multiply(BigDecimal.valueOf(monthsWorked));
    }

    @Override
    public void displayEmployeeDetails() {
        super.displayEmployeeDetails();
        System.out.println("Employee Type: Intern");
        System.out.println("Monthly Stipend: " + stipend);
        System.out.println("Monthly Allowance: " + allowance);
        System.out.println("Internship Duration (Months): " + internshipDurationMonths);
        System.out.println("Months Worked: " + monthsWorked);
        System.out.println("Total Internship Pay: " + salaryCalculation());
    }

    public BigDecimal getStipend() {
        return stipend;
    }

    public void setStipend(BigDecimal stipend) {
        if (stipend == null || stipend.signum() < 0) {
            throw new IllegalArgumentException("Stipend must be non-negative");
        }
        this.stipend = stipend;
    }

    public BigDecimal getAllowance() {
        return allowance;
    }

    public void setAllowance(BigDecimal allowance) {
        if (allowance == null || allowance.signum() < 0) {
            throw new IllegalArgumentException("Allowance must be non-negative");
        }
        this.allowance = allowance;
    }

    public int getInternshipDurationMonths() {
        return internshipDurationMonths;
    }

    public void setInternshipDurationMonths(int internshipDurationMonths) {
        this.internshipDurationMonths = internshipDurationMonths;
    }

    public int getMonthsWorked() {
        return monthsWorked;
    }

    public void setMonthsWorked(int monthsWorked) {
        this.monthsWorked = monthsWorked;
    }
}
