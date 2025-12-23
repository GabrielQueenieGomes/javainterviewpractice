package com.practice;

public class DeclareStrings {

	public void getValue(String country, String state) {
		System.out.println("Country: " + country);
		System.out.println("State: " + state);
		System.out.println("Both: " + country.concat(state));
		
		String obj = new String("USA");
		String obj2 = new String("NY");
		System.out.println(obj.concat(obj2));
	}
	
	public static void main(String[] args) {
		DeclareStrings obj = new DeclareStrings();
		obj.getValue("United States of America", "New York");
		
		DeclareStrings obj2 = new DeclareStrings();
		obj2.getValue("United States", "NYC");
	}
	
	public void appendValues(StringBuilder country, StringBuilder state) {
		StringBuilder sb = new StringBuilder();
		StringBuilder sb2 = new StringBuilder();
		System.out.println(sb.append(sb2)); // mutation, mutable
	}
}
