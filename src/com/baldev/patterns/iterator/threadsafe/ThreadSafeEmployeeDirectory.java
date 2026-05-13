package com.baldev.patterns.iterator.threadsafe;

import com.baldev.patterns.adapter.exercise3.Employee;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ThreadSafeEmployeeDirectory implements Iterable<Employee> {

    private final List<Employee> employees = new ArrayList<>();

    public synchronized void add(Employee employee){
        employees.add(employee);
    }

    @Override
    public synchronized Iterator<Employee> iterator() {
        return List.copyOf(employees).iterator();
    }
}
