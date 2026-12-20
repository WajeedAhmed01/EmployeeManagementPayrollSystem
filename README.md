# Employee Management and Payroll Processing System

## Overview

A Java 17+ console application that manages employees, departments, employee skills, payroll records, a FIFO payroll request queue, and employee reports. All data is stored in memory and is reset when the application exits.

## Technology and Java concepts

- Java 17
- OOP: abstraction, inheritance, encapsulation, polymorphism, method overriding, constructor chaining
- Collections: `ArrayList`, `HashMap`, `HashSet`, `ArrayDeque`, `LinkedHashMap`, `TreeMap`
- Multithreading: `ExecutorService`, `Callable`, `Future`, `AtomicInteger`, `ConcurrentHashMap`, `synchronized`, and `volatile`
- Monetary calculations use `BigDecimal`

## Project structure

```text
src/main/java/
  app/EmployeeManagementApplication.java
  exception/
  manager/
  model/
  util/InputValidator.java
```

## Run in IntelliJ IDEA

1. Open the `EmployeeManagementPayrollSystem` folder as a project.
2. Configure a JDK 17 or later.
3. Open `app/EmployeeManagementApplication.java`.
4. Run `EmployeeManagementApplication.main()`.

## Run from a terminal

From the project root:

### Windows PowerShell

```powershell
$files = Get-ChildItem -Recurse src/main/java -Filter *.java | ForEach-Object { $_.FullName }
New-Item -ItemType Directory -Force out | Out-Null
javac -encoding UTF-8 -d out $files
java -cp out app.EmployeeManagementApplication
```

### macOS / Linux

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src/main/java -name "*.java")
java -cp out app.EmployeeManagementApplication
```

## Main menu

1. Add Department
2. Display Departments
3. Add Permanent Employee
4. Add Contract Employee
5. Add Intern
6. Display All Employees
7. Search Employee By ID
8. Search Employee By Name
9. Update Employee
10. Remove Employee
11. Activate Employee
12. Deactivate Employee
13. Assign Employee To Department
14. Display Department Employees
15. Add Employee Skill
16. Remove Employee Skill
17. Display Employee Skills
18. Search Employees By Skill
19. Generate Payroll
20. Process Payroll Asynchronously
21. Display Payroll
22. Display Payroll History
23. Enqueue Payroll Request
24. View Pending Payroll Requests
25. Process Next Payroll Request
26. Remove Completed Requests
27. Display Payroll Queue
28. Employee Report In Insertion Order
29. Employee Report Sorted By ID
30. Exit
31. Process Bulk Payroll
32. Search Department By Name
33. Update Department
34. Remove Department

## Payroll calculation assumptions in this implementation

- Permanent employee gross pay = basic salary + HRA + DA + allowances; net pay = gross pay - deductions.
- Contract employee pay = hourly rate × hours worked.
- Intern pay = (monthly stipend + monthly allowance) × months worked.

## Verification performed

- All application Java sources compiled successfully using `javac`.
- A concurrent payroll smoke test processed three payrolls through a three-thread executor, verified three completed history records, and verified that a second processing attempt for an already completed payroll is rejected.
- A console smoke test added a department and permanent employee, generated payroll, processed it asynchronously, displayed history, and exited cleanly.

## Scope and limitations

- This is an in-memory console application. It does not use a database, file persistence, a GUI, Spring, Hibernate/JPA, REST APIs, microservices, or external frameworks.
- The employee update menu currently updates common employee details (name, age, email, contact number, and designation). Type-specific salary components are not edited through that menu.
- Payroll tasks are submitted to a fixed pool of three worker threads. The bulk option is the clearest way to exercise parallel processing.
