package com.payroll.contract;

import com.payroll.entity.Employee;
import com.payroll.value.Money;

/** Role interface: clients that only edit draft payrolls depend on this contract. */
public interface PayrollEditor {
    /** Preconditions: employee, allowance and deduction are non-null; payroll is DRAFT.
     * Postcondition: exactly one payslip for the employee is added, or state is unchanged. */
    void addEmployee(Employee employee, Money allowance, Money deduction);
}
