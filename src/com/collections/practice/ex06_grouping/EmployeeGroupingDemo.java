package com.collections.practice.ex06_grouping;

import com.collections.practice.model.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class EmployeeGroupingDemo {
    public static Map<String, List<Employee>> groupByDepartment(List<Employee> employees) {
        // TODO: Group employees by department using Map and List.
        throw new UnsupportedOperationException("groupByDepartment() is not implemented");
    }

    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee(101, "Zara", "Engineering", 85000),
                new Employee(102, "Amit", "Sales", 72000),
                new Employee(103, "Meera", "Engineering", 92000),
                new Employee(104, "Leo", "HR", 68000));

        System.out.println(groupByDepartment(employees));
    }
}