package com.payroll.entity;

import java.util.Objects;

import com.payroll.enums.EmploymentType;
import com.payroll.value.EmployeeId;
import com.payroll.value.Money;

public class Employee {
    private final EmployeeId id;
    private final String name;
    private final String email;
    private final String department;
    private final EmploymentType type;
    private final Money basicSalary;

    public Employee(EmployeeId id, String name, String email, String department,
                    EmploymentType type, Money basicSalary) {
        if (id == null || name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee ID and name are required");
        }
        if (email == null || !email.matches("[^@ ]+@[^@ ]+\\.[^@ ]+")) {
            throw new IllegalArgumentException("Enter a valid email");
        }
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department is required");
        }
        if (type == null || basicSalary == null || basicSalary.getPaise() <= 0) {
            throw new IllegalArgumentException("Employment type and positive salary are required");
        }

        this.id = id;
        this.name = name.trim();
        this.email = email.trim();
        this.department = department.trim();
        this.type = type;
        this.basicSalary = basicSalary;
    }

    public EmployeeId getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }
    public EmploymentType getType() { return type; }
    public Money getBasicSalary() { return basicSalary; }

    // Employees are identified by their employee ID.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Employee)) return false;
        Employee other = (Employee) obj;
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + department + " - " + type;
    }
}
