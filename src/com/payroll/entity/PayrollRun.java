package com.payroll.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.payroll.enums.PayrollStatus;
import com.payroll.contract.PayrollEditor;
import com.payroll.contract.PayrollProcessor;
import com.payroll.contract.PayrollReader;
import com.payroll.value.Money;
import com.payroll.value.PayPeriod;
import com.payroll.value.PaySlip;
import com.payroll.value.PayrollId;

public class PayrollRun implements PayrollEditor, PayrollProcessor, PayrollReader {
    private final PayrollId id;
    private final PayPeriod period;
    private final List<PaySlip> slips;
    private PayrollStatus status;

    public PayrollRun(PayPeriod period) {
        if (period == null) {
            throw new IllegalArgumentException("Pay period is required");
        }
        this.id = PayrollId.create();
        this.period = period;
        this.slips = new ArrayList<>();
        this.status = PayrollStatus.DRAFT;
    }

    /** Preconditions: non-null employee/amounts and DRAFT status.
     * Postcondition: one payslip is appended; duplicate/invalid requests leave state unchanged. */
    @Override
    public void addEmployee(Employee employee, Money allowance, Money deduction) {
        if (status != PayrollStatus.DRAFT) {
            throw new IllegalStateException("Processed payroll cannot be changed");
        }
        if (employee == null || allowance == null || deduction == null) {
            throw new IllegalArgumentException("Employee and salary amounts are required");
        }

        PaySlip slip = new PaySlip(employee.getId(), employee.getName(),
                employee.getDepartment(), period, employee.getBasicSalary(), allowance, deduction);

        if (slips.contains(slip)) {
            throw new IllegalArgumentException("Employee is already added");
        }
        slips.add(slip);
    }

    /** Preconditions: DRAFT status and at least one payslip. Postcondition: status is PROCESSED. */
    @Override
    public void process() {
        if (status != PayrollStatus.DRAFT) {
            throw new IllegalStateException("Payroll is already processed");
        }
        if (slips.isEmpty()) {
            throw new IllegalStateException("Add employees before processing payroll");
        }
        status = PayrollStatus.PROCESSED;
    }

    public PayrollId getId() { return id; }
    public PayPeriod getPeriod() { return period; }
    public PayrollStatus getStatus() { return status; }

    // Return a read-only copy so outside code cannot change the payroll list.
    @Override
    public List<PaySlip> getPaySlips() {
        return Collections.unmodifiableList(new ArrayList<>(slips));
    }

    @Override
    public Money getTotalNet() {
        Money total = Money.rupees(0);
        for (PaySlip slip : slips) {
            total = total.plus(slip.getNet());
        }
        return total;
    }
}
