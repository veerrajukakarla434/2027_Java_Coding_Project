package com.vkakarla.java8and21;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Java8Demo {

    public static void main(String[] args){
        System.out.println("WelCome to Java Coding problems");

        List<Employee> employees = Arrays.asList(
                new Employee("veer", 45000.00),
                new Employee("Ramesh", 300000),
                new Employee("Rajeev", 200000.00));
         // before Java 8
        for(Employee emp: employees){
            if(emp.getSalary()>100000){
                System.out.println(emp.getName());
            }

        }

        // after java8//
        // collecting as list
        List<String> empList = employees.stream().filter(e->e.getSalary()>100000).map(Employee::getName).collect(Collectors.toList());
        System.out.println(empList);
        // using streams printing through list
        employees.stream().filter(e->e.getSalary()>100000).map(Employee::getName).forEach(System.out::println);
  }


}
//  Why was Java 8 introduced?
class Employee {
    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}