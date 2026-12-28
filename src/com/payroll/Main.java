package com.payroll;

import com.payroll.ui.PayrollConsole;

/** Application entry point only. Console interaction is isolated in PayrollConsole (SRP). */
public final class Main {
    private Main() { }
    public static void main(String[] args) { PayrollConsole.main(args); }
}
