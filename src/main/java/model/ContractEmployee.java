package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ContractEmployee extends Employee {

    private BigDecimal hourlyRate;
    private int hoursWorked;

    public ContractEmployee(int employeeId, String name, int age, String email,
                            String contactNumber, String designation,
                            LocalDate joiningDate, boolean status,
                            Department department, BigDecimal hourlyRate,
                            int hoursWorked) {

        super(employeeId, name, age, email, contactNumber, designation,
                joiningDate, status, department);

        if (hourlyRate == null || hourlyRate.signum() < 0 || hoursWorked < 0) {
            throw new IllegalArgumentException("Hourly rate and hours worked must be non-negative");
        }
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public BigDecimal salaryCalculation() {
        return hourlyRate.multiply(BigDecimal.valueOf(hoursWorked));
    }

    @Override
    public void displayEmployeeDetails() {
        super.displayEmployeeDetails();
        System.out.println("Employee Type: Contract Employee");
        System.out.println("Hourly Rate: " + hourlyRate);
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Contract Salary: " + salaryCalculation());
    }

    public BigDecimal getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(BigDecimal hourlyRate) {
        if (hourlyRate == null || hourlyRate.signum() < 0) {
            throw new IllegalArgumentException("Hourly rate must be non-negative");
        }
        this.hourlyRate = hourlyRate;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(int hoursWorked) {
        if (hoursWorked < 0) {
            throw new IllegalArgumentException("Hours worked must be non-negative");
        }
        this.hoursWorked = hoursWorked;
    }
}
