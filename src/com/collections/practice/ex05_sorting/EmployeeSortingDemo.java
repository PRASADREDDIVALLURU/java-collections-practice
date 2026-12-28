package com.collections.practice.ex05_sorting;

import com.collections.practice.model.Employee;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EmployeeSortingDemo {
    public static void sortByName(List<Employee> employees) {
        // TODO: Sort employees with a Comparator by name.
        throw new UnsupportedOperationException("sortByName() is not implemented");
    }

    public static void sortBySalary(List<Employee> employees) {
        // TODO: Sort employees by descending salary.
        throw new UnsupportedOperationException("sortBySalary() is not implemented");
    }

    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>(List.of(
                new Employee(101, "Zara", "Engineering", 85000),
                new Employee(102, "Amit", "Sales", 72000),
                new Employee(103, "Meera", "Engineering", 92000)));

        // TODO: Exercise Comparable by sorting this copy naturally.
        employees.sort(null);
        System.out.println(employees);
    }
}