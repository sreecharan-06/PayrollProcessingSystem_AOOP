PAYROLL PROCESSING SYSTEM - AOOP (M1 / CO1)

ECLIPSE RUN STEPS
1. Extract the ZIP file.
2. Open Eclipse.
3. Select File -> Import -> Existing Projects into Workspace.
4. Select the extracted PayrollProcessingSystem_AOOP folder.
5. Click Finish.
6. Open src/com/payroll/Main.java.
7. Right-click and select Run As -> Java Application.

HOW TO USE
The program is interactive. It will show a menu and wait for your input.

1 - Add employee:
    Enter Employee ID, name, email, department, employment type,
    basic salary, allowance and deduction.
    Employment type: 1 = FULL_TIME, 2 = PART_TIME, 3 = CONTRACT.
    Salary amounts should be entered in whole rupees.

2 - Search payslip:
    Enter an Employee ID that you added. The matching payslip is shown.
    If the ID does not exist, the program displays a not-found message.

3 - View all payslips: displays all employees added in this run.
4 - Process payroll: changes status from DRAFT to PROCESSED.
5 - View payroll summary: displays payroll ID, month, employee count and total.
0 - Exit.

IMPORTANT
Add all employees before choosing Process payroll. After processing, the
system does not allow adding or changing employees for that payroll run.

M1 / CO1 CONCEPTS USED
- Classes and objects: Employee, PayrollRun and PaySlip
- Invariants and constructor validation
- Immutable value objects: Money, EmployeeId, PayrollId and PayPeriod
- Money stored as long paise instead of double
- equals() and hashCode()
- Defensive copying and read-only payslip list
- Enum types for employment type and payroll status
- State change from DRAFT to PROCESSED

AOOP CO1-CO3 EXTENSION
----------------------
This version adds role interfaces and method contracts (CO2), allowance strategies,
a repository abstraction, dependency inversion, and a separated console entry point (CO3).
See CO1_CO2_CO3_SYLLABUS_MAPPING.txt for the complete syllabus-to-code mapping,
UML_CLASS_DIAGRAM.puml for the class diagram source, DESIGN_EVALUATION.txt for design
analysis, and com/payroll/tests/PayrollContractTests.java for executable contract tests.

Compile on Windows:
  dir /s /b src\*.java > sources.txt
  javac -d bin @sources.txt

Run application:
  java -cp bin com.payroll.Main

Run contract tests:
  java -cp bin com.payroll.tests.PayrollContractTests
