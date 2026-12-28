package com.payroll.tests;

import java.time.YearMonth;
import com.payroll.contract.PayrollEditor;
import com.payroll.contract.PayrollProcessor;
import com.payroll.contract.PayrollReader;
import com.payroll.entity.Employee;
import com.payroll.enums.EmploymentType;
import com.payroll.policy.PercentageAllowancePolicy;
import com.payroll.repository.InMemoryPayrollRepository;
import com.payroll.service.PayrollService;
import com.payroll.value.EmployeeId;
import com.payroll.value.Money;
import com.payroll.value.PayPeriod;

/** Run this class to verify preconditions, postconditions, invariants and interface substitutability. */
public final class PayrollContractTests {
    private static int passed;
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError("FAILED: " + message);
        passed++;
        System.out.println("PASS: " + message);
    }
    private static void expectFailure(Runnable action, String message) {
        try { action.run(); throw new AssertionError("Expected failure: " + message); }
        catch (IllegalArgumentException | IllegalStateException expected) {
            passed++; System.out.println("PASS: " + message);
        }
    }
    public static void main(String[] args) {
        InMemoryPayrollRepository repo = new InMemoryPayrollRepository();
        PayrollService service = new PayrollService(new PayPeriod(YearMonth.of(2026, 12)), repo,
                new PercentageAllowancePolicy(10));
        // LSP / role interfaces: service can be substituted wherever each contract is expected.
        PayrollEditor editor = service;
        PayrollProcessor processor = service;
        PayrollReader reader = service;
        Employee employee = new Employee(new EmployeeId("E100"), "Asha Rao", "asha@example.com",
                "Engineering", EmploymentType.FULL_TIME, Money.rupees(30000));
        editor.addEmployee(employee, Money.rupees(3000), Money.rupees(1000));
        check(reader.getPaySlips().size() == 1, "postcondition: employee creates one payslip");
        check(reader.getTotalNet().equals(Money.rupees(32000)), "postcondition: net salary is correct");
        expectFailure(() -> editor.addEmployee(employee, Money.rupees(1), Money.rupees(0)),
                "duplicate employee rejected; invariant preserved");
        expectFailure(() -> editor.addEmployee(null, Money.rupees(0), Money.rupees(0)),
                "null employee precondition enforced");
        processor.process();
        check(service.getPayroll().getStatus().name().equals("PROCESSED"), "process postcondition changes status");
        expectFailure(() -> editor.addEmployee(employee, Money.rupees(0), Money.rupees(0)),
                "processed payroll cannot be modified");
        expectFailure(processor::process, "processing twice is rejected");
        check(repo.findById(service.getPayrollId()).isPresent(), "repository stores payroll by typed ID");
        check(new PercentageAllowancePolicy(10).calculate(employee).equals(Money.rupees(3000)),
                "strategy policy calculates percentage allowance");
        System.out.println("\nContract tests passed: " + passed);
    }
}
