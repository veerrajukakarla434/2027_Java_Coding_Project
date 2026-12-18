package com.vkakarla.java8and21;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;

public class Example {

    public static void main(String [] abc){
        MyFunctionalInterface msg = ()->{
            return "Hello";
        };

        System.out.println(msg.hello());
        // Iterating collections (List) using foreach loop
        List<String> list=new ArrayList<String>();
        list.add("Rick");
        list.add("Negan");
        list.add("Daryl");
        list.add("Glenn");
        list.add("Carl");

        list.forEach((names)-> System.out.println(names) );

       // Iterating Map in Java 8 using Lambda expression

        Map<String, Integer> prices = new HashMap<>();
        prices.put("Apple", 50);
        prices.put("Orange", 20);
        prices.put("Banana", 10);
        prices.put("Grapes", 40);
        prices.put("Papaya", 50);

		// Iterate without using Lambda
		   for (Map.Entry<String, Integer> entry : prices.entrySet()) {
		   System.out.println("Fruit: " + entry.getKey() + ", Price: " + entry.getValue());
		   }

        // using Lambda expression

        prices.forEach((k,v)-> System.out.println(k+ " "+v));

        // 1. Write a lambda to check whether a number is even.

        IntPredicate isEven = n->n % 2==0;
        boolean result =isEven.test(22);
        System.out.println(result);

        // 2. Find the square of a number

        IntUnaryOperator sqare = n-> n*n;
        int result1 = sqare.applyAsInt(9);
        System.out.println(result1);

      // 3. Sort a list of employees by salary

        List<Employee> employees = new ArrayList<>(List.of(
                new Employee("Ananya", 145_000),
                new Employee("Rohan", 85_000),
                new Employee("Meera", 115_000)
        ));


        employees.sort((e1,e2)-> Double.compare(e1.getSalary(), e2.getSalary()));


    }






}
