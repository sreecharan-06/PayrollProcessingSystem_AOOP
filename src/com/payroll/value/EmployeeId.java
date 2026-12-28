package com.payroll.value;

import java.util.Objects;

public final class EmployeeId {
    private final String value;

    public EmployeeId(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee ID is required");
        }
        this.value = value.trim();
    }

    public String getValue() { return value; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof EmployeeId)) return false;
        EmployeeId other = (EmployeeId) obj;
        return value.equals(other.value);
    }

    @Override
    public int hashCode() { return Objects.hash(value); }

    @Override
    public String toString() { return value; }
}
