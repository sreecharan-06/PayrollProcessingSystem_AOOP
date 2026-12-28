package com.payroll.service;

import java.util.List;
import com.payroll.contract.PayrollEditor;
import com.payroll.contract.PayrollProcessor;
import com.payroll.contract.PayrollReader;
import com.payroll.entity.Employee;
import com.payroll.entity.PayrollRun;
import com.payroll.policy.AllowancePolicy;
import com.payroll.repository.PayrollRepository;
import com.payroll.value.Money;
import com.payroll.value.PayPeriod;
import com.payroll.value.PaySlip;
import com.payroll.enums.PayrollStatus;
import com.payroll.value.PayrollId;

/** Application service: coordinates domain objects and repository abstraction (DIP). */
public final class PayrollService implements PayrollEditor, PayrollProcessor, PayrollReader {
    private final PayrollRun payroll;
    private final PayrollRepository repository;
    private final AllowancePolicy allowancePolicy;

    public PayrollService(PayPeriod period, PayrollRepository repository, AllowancePolicy policy) {
        if (period == null || repository == null || policy == null)
            throw new IllegalArgumentException("Period, repository and allowance policy are required");
        this.payroll = new PayrollRun(period);
        this.repository = repository;
        this.allowancePolicy = policy;
        repository.save(payroll);
    }
    @Override public void addEmployee(Employee employee, Money allowance, Money deduction) {
        payroll.addEmployee(employee, allowance, deduction);
        repository.save(payroll);
    }
    /** Applies selected Strategy policy then delegates to the domain contract. */
    public void addEmployeeUsingPolicy(Employee employee, Money deduction) {
        addEmployee(employee, allowancePolicy.calculate(employee), deduction);
    }
    @Override public void process() {
        payroll.process();
        repository.save(payroll);
    }
    @Override public List<PaySlip> getPaySlips() { return payroll.getPaySlips(); }
    @Override public Money getTotalNet() { return payroll.getTotalNet(); }
    public PayrollId getPayrollId() { return payroll.getId(); }
    public PayPeriod getPeriod() { return payroll.getPeriod(); }
    public PayrollStatus getStatus() { return payroll.getStatus(); }
    public PayrollRun getPayroll() { return payroll; }
}
