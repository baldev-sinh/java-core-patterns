package com.baldev.patterns.iterator.exercise;

import com.baldev.patterns.adapter.exercise3.Employee;

import java.util.List;
import java.util.NoSuchElementException;

public class EmployeeIterator implements Iterator<Employee> {

    private final List<Employee> employees;
    int position;

    public EmployeeIterator(List<Employee> employees) {
        this.employees = employees;
    }

    @Override
    public boolean hasNext() {
        return position < employees.size();
    }

    @Override
    public Employee next() {
        if(!hasNext()){
            throw new NoSuchElementException("No more employees available");
        }
        return employees.get(position++);
    }
}
