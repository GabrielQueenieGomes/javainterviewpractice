package com.practice;

public class VariablePractice {
// datatype variable = value;
	
	static int a = 10;
	static String b = "sarower"; // literal, stored in a pool, more powerful, immutable, impossible to change
	static char c = 's';
	double d = 2.75;
	Object e = 20;
	
	public void getValue(Object e, Object f) {

		System.out.println(e);
	}
	
	public static void main(String[] args) { // object of array
		String obj = new String("sarower"); // stored in a heap only when in class, mutable, values subject to change
		System.out.println(obj); // Final pool = immutable
		obj.concat("Ahmmed"); // to concate is to test for mutability
		System.out.println("Sarower" + " Ahmmed"); // Plus sign behaves as heap
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);

		// String is both class and Java literal
		
		VariablePractice obj2 = new VariablePractice();
		obj2.getSalary();
	}

	public void getSalary() {
		System.out.println("Void method");
		StringBuffer sf = new StringBuffer("Smart Tech");
		sf.append("IT Solutions");
		System.out.println(sf);
		StringBuilder sb = new StringBuilder("Information Technology");
		sb.append("Computer Science");
		System.out.println(sb);
	}
	
}
