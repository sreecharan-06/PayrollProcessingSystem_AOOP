package com.payroll.contract;

import java.util.List;
import com.payroll.value.Money;
import com.payroll.value.PaySlip;

/** Read-only role interface. Implementations must not expose mutable internal state. */
public interface PayrollReader {
    List<PaySlip> getPaySlips();
    Money getTotalNet();
}
