package com.payroll.contract;

/** Role interface for processing a payroll. */
public interface PayrollProcessor {
    /** Precondition: payroll is DRAFT and contains at least one payslip.
     * Postcondition: status becomes PROCESSED. Repeated processing is rejected. */
    void process();
}
