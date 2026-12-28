PAYROLL PROCESSING SYSTEM - AOOP
================================

This is a simple Java 17 Eclipse project for the Payroll Processing System.
It demonstrates the object modelling topics from M1 / CO1.

HOW TO OPEN IN ECLIPSE
1. Extract this ZIP file.
2. Open Eclipse.
3. Select File -> Import.
4. Choose General -> Existing Projects into Workspace.
5. Select the extracted PayrollProcessingSystem_AOOP folder.
6. Click Finish.
7. Open src/com/payroll/Main.java and select Run As -> Java Application.

WHAT THE PROGRAM DOES
- Stores employee details.
- Checks employee details when an object is created.
- Stores salary in paise using long, not double.
- Adds allowance and subtracts deduction.
- Creates a payslip for every employee.
- Creates a payroll for one month.
- Changes payroll status from DRAFT to PROCESSED.
- Does not allow changes after processing.

M1 / CO1 TOPICS USED
- Objects and invariants: Employee checks its details in the constructor.
- Immutable objects: Money, PayPeriod and PaySlip have final fields.
- Money: salary is stored in paise to avoid double calculation errors.
- Identity: Employee uses EmployeeId for equals and hashCode.
- Typed IDs: EmployeeId and PayrollId are separate classes.
- Defensive copying: getPaySlips returns a read-only copy of the list.
- Temporal invariant: PayrollRun accepts employees only in DRAFT status.
- Collections: ArrayList stores the payslips in insertion order.

The sample salary values are for demonstration only.
