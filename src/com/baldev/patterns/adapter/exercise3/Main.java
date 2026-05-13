package com.baldev.patterns.adapter.exercise3;

public class Main {
    public static void main(String[] args) {

        LegacyEmployee legacyEmployee = new LegacyEmployee("101", "Baldevsinh Parmar");

        EmployeeAdapter adapter = new EmployeeAdapter();
        Employee employee = adapter.convert(legacyEmployee);

        System.out.println(employee);
    }
}
