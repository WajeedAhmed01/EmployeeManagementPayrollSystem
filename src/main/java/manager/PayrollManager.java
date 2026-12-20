
package manager;

import exception.PayrollProcessingException;
import model.ContractEmployee;
import model.Employee;
import model.Intern;
import model.Payroll;
import model.PayrollResult;
import model.PayrollStatus;
import model.PermanentEmployee;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

public class PayrollManager {

    private EmployeeManager employeeManager;

    private List<PayrollResult> payrollHistory;

    private Map<Integer, PayrollResult> payrollMap;

    private Map<Integer, Payroll> payrollRecords;

    private ExecutorService executorService;

    private AtomicInteger payrollIdCounter;

    private volatile boolean acceptingPayrollTasks;

    public PayrollManager(
            EmployeeManager employeeManager,
            ExecutorService executorService) {

        this.employeeManager = employeeManager;
        this.executorService = executorService;

        this.payrollHistory =
                Collections.synchronizedList(new ArrayList<>());

        this.payrollMap = new ConcurrentHashMap<>();

        this.payrollRecords = new ConcurrentHashMap<>();

        this.payrollIdCounter = new AtomicInteger(1);

        this.acceptingPayrollTasks = true;
    }

    public Payroll generatePayroll(int employeeId) {

        Employee employee =
                employeeManager.getEmployeeById(employeeId);

        BigDecimal grossSalary;
        BigDecimal allowances = BigDecimal.ZERO;
        BigDecimal deductions = BigDecimal.ZERO;

        String payBasis;

        if (employee instanceof PermanentEmployee) {

            PermanentEmployee permanentEmployee =
                    (PermanentEmployee) employee;

            allowances = permanentEmployee.getAllowances();

            deductions = permanentEmployee.getDeductions();

            grossSalary = permanentEmployee.getBasicSalary()
                    .add(permanentEmployee.getHra())
                    .add(permanentEmployee.getDa())
                    .add(allowances);

            payBasis = "Monthly Salary";

        } else if (employee instanceof ContractEmployee) {

            grossSalary = employee.salaryCalculation();

            payBasis = "Contract Based";

        } else if (employee instanceof Intern) {

            grossSalary = employee.salaryCalculation();

            payBasis = "Monthly Stipend";

        } else {

            throw new PayrollProcessingException(
                    "Unsupported Employee Type");
        }

        BigDecimal netSalary = grossSalary.subtract(deductions);

        int payrollId = payrollIdCounter.getAndIncrement();

        Payroll payroll = new Payroll(
                payrollId,
                employee.getEmployeeId(),
                employee.getName(),
                payBasis,
                allowances,
                deductions,
                grossSalary,
                netSalary,
                PayrollStatus.PENDING,
                LocalDate.now()
        );

        payrollRecords.put(payrollId, payroll);

        return payroll;
    }

    public void processPayroll(int payrollId) {

        Payroll payroll = getPayrollById(payrollId);

        synchronized (payroll) {

            if (payroll.getStatus() != PayrollStatus.PENDING) {

                throw new PayrollProcessingException(
                        "Payroll Already Processed Or In Progress");
            }

            payroll.setStatus(PayrollStatus.PROCESSING);
        }

        try {

            PayrollResult result = new PayrollResult(
                    payroll.getPayrollId(),
                    payroll.getEmployeeId(),
                    payroll.getEmployeeName(),
                    payroll.getGrossSalary(),
                    payroll.getNetSalary(),
                    PayrollStatus.COMPLETED,
                    LocalDate.now(),
                    "Payroll Processed Successfully"
            );

            payrollMap.put(payrollId, result);

            synchronized (payrollHistory) {
                payrollHistory.add(result);
            }

            synchronized (payroll) {
                payroll.setStatus(PayrollStatus.COMPLETED);
            }

        } catch (Exception exception) {

            payrollMap.remove(payrollId);
            synchronized (payrollHistory) {
                payrollHistory.removeIf(result -> result.getPayrollId() == payrollId);
            }

            synchronized (payroll) {

                payroll.setStatus(PayrollStatus.FAILED);
            }

            throw new PayrollProcessingException(
                    "Payroll Processing Failed: " + exception.getMessage(), exception);
        }
    }

    public synchronized Future<PayrollResult> processPayrollAsync(int payrollId) {
        if (!acceptingPayrollTasks || executorService.isShutdown()) {
            throw new PayrollProcessingException(
                    "Payroll Processing Is Not Accepting New Tasks");
        }

        Callable<PayrollResult> task = () -> {
            processPayroll(payrollId);
            return getPayrollResultById(payrollId);
        };

        return executorService.submit(task);
    }

    public List<Future<PayrollResult>> processBulkPayroll(
            List<Integer> payrollIds) {

        List<Future<PayrollResult>> futures = new ArrayList<>();

        for (Integer payrollId : payrollIds) {

            futures.add(processPayrollAsync(payrollId));
        }

        return futures;
    }

    public synchronized void stopAcceptingPayrollTasks() {
        acceptingPayrollTasks = false;
    }

    public Payroll getPayrollById(int payrollId) {

        Payroll payroll = payrollRecords.get(payrollId);

        if (payroll == null) {

            throw new PayrollProcessingException(
                    "Payroll Record Not Found");
        }

        return payroll;
    }

    public Payroll getLatestPayrollByEmployeeId(int employeeId) {

        Payroll latestPayroll = null;

        for (Payroll payroll : payrollRecords.values()) {

            if (payroll.getEmployeeId() == employeeId) {

                if (latestPayroll == null ||
                        payroll.getPayrollId() >
                                latestPayroll.getPayrollId()) {

                    latestPayroll = payroll;
                }
            }
        }

        return latestPayroll;
    }

    public PayrollResult getPayrollResultById(int payrollId) {

        PayrollResult result = payrollMap.get(payrollId);

        if (result == null) {

            throw new PayrollProcessingException(
                    "Payroll Result Not Found");
        }

        return result;
    }

    public List<PayrollResult> getPayrollHistory() {

        synchronized (payrollHistory) {

            return new ArrayList<>(payrollHistory);
        }
    }

    public void displayPayrollHistory() {

        List<PayrollResult> history = getPayrollHistory();

        for (PayrollResult result : history) {

            result.displayPayrollResult();
        }
    }

    public void displayPayroll(int payrollId) {

        Payroll payroll = getPayrollById(payrollId);

        payroll.displayPayrollDetails();
    }
}
