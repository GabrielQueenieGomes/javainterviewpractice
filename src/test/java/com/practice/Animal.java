package com.practice;

import java.util.Map;
import java.util.TreeMap;

public class Animal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Map<String,Integer> myMap = new HashMap<>();
		Map<String,String> myMap = new TreeMap<>();
		myMap.put("Name", null);
		myMap.put("Salary", null);
		// myMap.put("Salary",5000);
		// myMap.put("Salary","5000");
		// myMap.put("null",5000);
		// myMap.put("Name1","Sarower");
		// myMap.put("Name",5000);
		// myMap.put("Name2","Adam");
		// myMap.put("Salary",null);
		// myMap.put(null,"Adam");
		System.out.println(myMap);

	}

}
