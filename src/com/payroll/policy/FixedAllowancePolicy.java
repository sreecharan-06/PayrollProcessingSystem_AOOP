package com.payroll.policy;
import com.payroll.entity.Employee;
import com.payroll.value.Money;
/** Strategy implementation: same fixed allowance for each employee. */
public final class FixedAllowancePolicy implements AllowancePolicy {
    private final Money amount;
    public FixedAllowancePolicy(Money amount) {
        if (amount == null) throw new IllegalArgumentException("Allowance is required");
        this.amount = amount;
    }
    @Override public Money calculate(Employee employee) {
        if (employee == null) throw new IllegalArgumentException("Employee is required");
        if (!amount.getCurrency().equals(employee.getBasicSalary().getCurrency()))
            throw new IllegalArgumentException("Currency mismatch");
        return amount;
    }
}
