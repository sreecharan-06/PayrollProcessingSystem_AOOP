package com.payroll.policy;
import com.payroll.entity.Employee;
import com.payroll.value.Money;
/** Strategy implementation: allowance is a percentage of basic salary. */
public final class PercentageAllowancePolicy implements AllowancePolicy {
    private final int percentage;
    public PercentageAllowancePolicy(int percentage) {
        if (percentage < 0 || percentage > 100) throw new IllegalArgumentException("Percentage must be 0..100");
        this.percentage = percentage;
    }
    @Override public Money calculate(Employee employee) {
        if (employee == null) throw new IllegalArgumentException("Employee is required");
        return new Money(Math.multiplyExact(employee.getBasicSalary().getPaise(), percentage) / 100,
                employee.getBasicSalary().getCurrency());
    }
}
