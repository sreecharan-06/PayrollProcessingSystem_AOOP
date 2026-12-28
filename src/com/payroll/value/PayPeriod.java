package com.payroll.value;

import java.time.YearMonth;
import java.util.Objects;

public final class PayPeriod {
    private final YearMonth month;

    public PayPeriod(YearMonth month) {
        if (month == null) {
            throw new IllegalArgumentException("Month is required");
        }
        this.month = month;
    }

    public YearMonth getMonth() { return month; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof PayPeriod)) return false;
        PayPeriod other = (PayPeriod) obj;
        return month.equals(other.month);
    }

    @Override
    public int hashCode() { return Objects.hash(month); }

    @Override
    public String toString() { return month.toString(); }
}
