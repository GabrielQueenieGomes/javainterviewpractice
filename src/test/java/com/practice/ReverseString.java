package com.practice;

public class ReverseString {

	public void getName(String name) {
		System.out.println("Before Reverse = " + name);
		System.out.println("Number of letters = " + name.length());
		System.out.println("Index of last letter = " + (name.length() - 1));
		
		// Beginner level, predefined
		StringBuffer sb = new StringBuffer(name); // convert String to StringBuffer
		System.out.println("After Reverse = " + sb.reverse());
		
		if(name.equals(sb.reverse().toString())) {
			System.out.println("Correct Match!");
		} else {
			System.out.println("failure :(");
		}
		
		// Negative for loop, without reverse method
		for (int i = name.length() - 1; i >= 0; i--) {
			System.out.print(name.charAt(i));
		}
		
		String reverseName = null;
		if(name.equals(reverseName)) {
			System.out.println("Correct Match!");
		} else {
			System.out.println("failure :(");
		}
		
		for (int i = name.length() - 1; i >= 0; i--) {
			System.out.println("Each letter = " + name.charAt(i));
			reverseName = reverseName + name.charAt(i);
		}
		
		System.out.println("Position index of 1 = " + name.substring(1));
		System.out.println("Position index of s = " + name.indexOf('s'));
		System.out.println("Find character based on index = " + name.charAt(0));
		System.out.println("Equal or not? " + name.equals("SAROWER"));
		System.out.println("Equal or not? " + name.equalsIgnoreCase("SAROWER"));
		
		// convert String to integer
		
		String value = "11";
		String value2 = "20";
		int total = Integer.parseInt(value2) + Integer.parseInt(value);
		System.out.println(total);
	}
	
	public static void main(String[] args) {
		ReverseString obj = new ReverseString();
		obj.getName("sarower");
	}
}
