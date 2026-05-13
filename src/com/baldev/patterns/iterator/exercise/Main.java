package com.baldev.patterns.iterator.exercise;

import com.baldev.patterns.adapter.exercise3.Employee;

public class Main {

    public static void main(String[] args) {

        EmployeeCollection collection = new EmployeeCollection();
        collection.add(new Employee(1, "Baldev"));
        collection.add(new Employee(2, "Rahul"));
        collection.add(new Employee(3, "Amit"));

        Iterator<Employee> iterator = collection.iterator();

        while (iterator.hasNext()){
            System.out.println(iterator.next());
        }
    }
}
