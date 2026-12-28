package com.payroll.value;

import java.util.Objects;

// Money is stored in paise to avoid decimal calculation errors.
public final class Money {
    private final long paise;
    private final String currency;

    public Money(long paise, String currency) {
        if (paise < 0) {
            throw new IllegalArgumentException("Money cannot be negative");
        }
        if (currency == null || !currency.matches("[A-Z]{3}")) {
            throw new IllegalArgumentException("Use a valid currency code");
        }
        this.paise = paise;
        this.currency = currency;
    }

    public static Money rupees(long amount) {
        return new Money(Math.multiplyExact(amount, 100), "INR");
    }

    public long getPaise() { return paise; }
    public String getCurrency() { return currency; }

    private void checkCurrency(Money other) {
        if (other == null || !currency.equals(other.currency)) {
            throw new IllegalArgumentException("Currency should be the same");
        }
    }

    public Money plus(Money other) {
        checkCurrency(other);
        return new Money(Math.addExact(paise, other.paise), currency);
    }

    public Money minus(Money other) {
        checkCurrency(other);
        if (other.paise > paise) {
            throw new IllegalArgumentException("Amount cannot become negative");
        }
        return new Money(paise - other.paise, currency);
    }

    public Money times(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Number cannot be negative");
        }
        return new Money(Math.multiplyExact(paise, number), currency);
    }

    public Money allocate(int parts) {
        if (parts <= 0) {
            throw new IllegalArgumentException("Parts must be greater than zero");
        }
        return new Money(paise / parts, currency);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Money)) return false;
        Money other = (Money) obj;
        return paise == other.paise && currency.equals(other.currency);
    }

    @Override
    public int hashCode() { return Objects.hash(paise, currency); }

    @Override
    public String toString() {
        return currency + " " + (paise / 100) + "." + String.format("%02d", paise % 100);
    }
}
