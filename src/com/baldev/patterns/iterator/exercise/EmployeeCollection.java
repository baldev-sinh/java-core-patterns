package com.baldev.patterns.iterator.exercise;

import com.baldev.patterns.adapter.exercise3.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeCollection implements IterableCollection{

    private final List<Employee> employees = new ArrayList<>();

    public void add(Employee employee){
        employees.add(employee);
    }

    @Override
    public Iterator<Employee> iterator() {
        return new EmployeeIterator(employees);
    }
}
