package com.payroll.ui;

import java.time.YearMonth;
import java.util.List;
import java.util.Scanner;

import com.payroll.entity.Employee;
import com.payroll.service.PayrollService;
import com.payroll.repository.InMemoryPayrollRepository;
import com.payroll.policy.FixedAllowancePolicy;
import com.payroll.enums.EmploymentType;
import com.payroll.enums.PayrollStatus;
import com.payroll.value.EmployeeId;
import com.payroll.value.Money;
import com.payroll.value.PayPeriod;
import com.payroll.value.PaySlip;

public class PayrollConsole {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PayrollService payroll = new PayrollService(new PayPeriod(YearMonth.now()),
                new InMemoryPayrollRepository(), new FixedAllowancePolicy(Money.rupees(0)));
        boolean running = true;

        System.out.println("====================================");
        System.out.println("       PAYROLL PROCESSING SYSTEM");
        System.out.println("====================================");
        System.out.println("Pay period: " + payroll.getPeriod());

        while (running) {
            System.out.println("\n----------- MAIN MENU -----------");
            System.out.println("1. Add employee");
            System.out.println("2. Search payslip using Employee ID");
            System.out.println("3. View all payslips");
            System.out.println("4. Process payroll");
            System.out.println("5. View payroll summary");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            String choice = sc.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        addEmployee(sc, payroll);
                        break;
                    case "2":
                        searchPayslip(sc, payroll);
                        break;
                    case "3":
                        showAllPayslips(payroll);
                        break;
                    case "4":
                        payroll.process();
                        System.out.println("Payroll processed successfully.");
                        System.out.println("Status: " + payroll.getStatus());
                        break;
                    case "5":
                        showSummary(payroll);
                        break;
                    case "0":
                        running = false;
                        System.out.println("Thank you for using Payroll Processing System.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter 0 to 5.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        sc.close();
    }

    private static void addEmployee(Scanner sc, PayrollService payroll) {
        if (payroll.getStatus() != PayrollStatus.DRAFT) {
            System.out.println("Payroll is already processed. New employees cannot be added.");
            return;
        }

        System.out.println("\n------ ENTER EMPLOYEE DETAILS ------");
        System.out.print("Employee ID: ");
        String id = sc.nextLine().trim();
        System.out.print("Employee name: ");
        String name = sc.nextLine().trim();
        System.out.print("Email: ");
        String email = sc.nextLine().trim();
        System.out.print("Department: ");
        String department = sc.nextLine().trim();

        System.out.println("Employment type: 1. FULL_TIME  2. PART_TIME  3. CONTRACT");
        System.out.print("Choose employment type: ");
        String typeChoice = sc.nextLine().trim();
        EmploymentType type;
        if (typeChoice.equals("1")) {
            type = EmploymentType.FULL_TIME;
        } else if (typeChoice.equals("2")) {
            type = EmploymentType.PART_TIME;
        } else if (typeChoice.equals("3")) {
            type = EmploymentType.CONTRACT;
        } else {
            System.out.println("Invalid employment type.");
            return;
        }

        long basic = readAmount(sc, "Basic salary (in rupees): ");
        long allowance = readAmount(sc, "Allowance (in rupees): ");
        long deduction = readAmount(sc, "Deduction (in rupees): ");

        Employee employee = new Employee(new EmployeeId(id), name, email, department,
                type, Money.rupees(basic));
        payroll.addEmployee(employee, Money.rupees(allowance), Money.rupees(deduction));
        System.out.println("Employee added successfully.");
    }

    private static long readAmount(Scanner sc, String message) {
        System.out.print(message);
        String value = sc.nextLine().trim();
        long amount = Long.parseLong(value);
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative.");
        }
        return amount;
    }

    private static void searchPayslip(Scanner sc, PayrollService payroll) {
        System.out.print("Enter Employee ID to search: ");
        String id = sc.nextLine().trim();
        EmployeeId searchId = new EmployeeId(id);

        for (PaySlip slip : payroll.getPaySlips()) {
            if (slip.getEmployeeId().equals(searchId)) {
                System.out.println("\nPayslip found:");
                System.out.println(slip);
                return;
            }
        }
        System.out.println("No employee found with ID: " + id);
    }

    private static void showAllPayslips(PayrollService payroll) {
        List<PaySlip> slips = payroll.getPaySlips();
        if (slips.isEmpty()) {
            System.out.println("No employees added yet.");
            return;
        }
        for (PaySlip slip : slips) {
            System.out.println(slip);
        }
    }

    private static void showSummary(PayrollService payroll) {
        System.out.println("\n------ PAYROLL SUMMARY ------");
        System.out.println("Payroll ID: " + payroll.getPayrollId());
        System.out.println("Pay period: " + payroll.getPeriod());
        System.out.println("Employees: " + payroll.getPaySlips().size());
        System.out.println("Total net salary: " + payroll.getTotalNet());
        System.out.println("Status: " + payroll.getStatus());
    }
}
