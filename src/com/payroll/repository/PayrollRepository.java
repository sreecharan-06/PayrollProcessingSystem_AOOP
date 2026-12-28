package com.payroll.repository;

import java.util.Optional;
import com.payroll.entity.PayrollRun;
import com.payroll.value.PayrollId;

/** Abstraction over payroll persistence (Repository pattern). */
public interface PayrollRepository {
    void save(PayrollRun payroll);
    Optional<PayrollRun> findById(PayrollId id);
}
