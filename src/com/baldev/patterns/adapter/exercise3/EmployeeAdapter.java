package com.baldev.patterns.adapter.exercise3;

public class EmployeeAdapter {

    public Employee convert(LegacyEmployee legacyEmployee) {
        return new Employee(Integer.parseInt(legacyEmployee.getEmpCode()),
                legacyEmployee.getFullName());
    }
}
