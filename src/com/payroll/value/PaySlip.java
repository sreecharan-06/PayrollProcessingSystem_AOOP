package com.payroll.value;

import java.util.Objects;

// A payslip keeps the salary details calculated for one employee.
public final class PaySlip {
    private final EmployeeId employeeId;
    private final String employeeName;
    private final String department;
    private final PayPeriod period;
    private final Money basic;
    private final Money allowance;
    private final Money deduction;
    private final Money net;

    public PaySlip(EmployeeId employeeId, String employeeName, String department,
                   PayPeriod period, Money basic, Money allowance, Money deduction) {
        if (employeeId == null || employeeName == null || department == null || period == null
                || basic == null || allowance == null || deduction == null) {
            throw new IllegalArgumentException("Payslip details cannot be empty");
        }
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.period = period;
        this.basic = basic;
        this.allowance = allowance;
        this.deduction = deduction;
        this.net = basic.plus(allowance).minus(deduction);
    }

    public EmployeeId getEmployeeId() { return employeeId; }
    public PayPeriod getPeriod() { return period; }
    public Money getBasic() { return basic; }
    public Money getAllowance() { return allowance; }
    public Money getDeduction() { return deduction; }
    public Money getNet() { return net; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof PaySlip)) return false;
        PaySlip other = (PaySlip) obj;
        return employeeId.equals(other.employeeId) && period.equals(other.period);
    }

    @Override
    public int hashCode() { return Objects.hash(employeeId, period); }

    @Override
    public String toString() {
        return "\nEmployee: " + employeeName + " (" + employeeId + ")"
                + "\nDepartment: " + department
                + "\nMonth: " + period
                + "\nBasic salary: " + basic
                + "\nAllowance: " + allowance
                + "\nDeduction: " + deduction
                + "\nNet salary: " + net + "\n";
    }
}
