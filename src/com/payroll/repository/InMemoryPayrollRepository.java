package com.payroll.repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import com.payroll.entity.PayrollRun;
import com.payroll.value.PayrollId;

/** In-memory adapter. Can be replaced by a database adapter without changing the service. */
public final class InMemoryPayrollRepository implements PayrollRepository {
    private final Map<PayrollId, PayrollRun> data = new HashMap<>();
    @Override public void save(PayrollRun payroll) {
        if (payroll == null) throw new IllegalArgumentException("Payroll is required");
        data.put(payroll.getId(), payroll);
    }
    @Override public Optional<PayrollRun> findById(PayrollId id) {
        if (id == null) throw new IllegalArgumentException("Payroll ID is required");
        return Optional.ofNullable(data.get(id));
    }
}
