package com.vkakarla.java8and21;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    }



}
