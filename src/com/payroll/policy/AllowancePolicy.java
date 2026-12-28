package com.payroll.policy;
import com.payroll.entity.Employee;
import com.payroll.value.Money;
/** Strategy role: every policy returns a non-negative allowance in the employee's currency. */
public interface AllowancePolicy { Money calculate(Employee employee); }
