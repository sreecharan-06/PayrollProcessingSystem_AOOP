package com.payroll.value;

import java.util.UUID;
import java.util.Objects;

public final class PayrollId {
    private final String value;

    public PayrollId(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Payroll ID is required");
        }
        this.value = value.trim();
    }

    public static PayrollId create() {
        return new PayrollId("PAY-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof PayrollId)) return false;
        PayrollId other = (PayrollId) obj;
        return value.equals(other.value);
    }

    @Override
    public int hashCode() { return Objects.hash(value); }

    @Override
    public String toString() { return value; }
}
