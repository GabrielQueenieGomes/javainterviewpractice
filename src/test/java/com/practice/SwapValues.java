package com.practice;

public class SwapValues {
	
	public void getValue(int e, int f) {
		e = e + f;
		f = e - f;

		System.out.println(e);
		System.out.println(f);
		System.out.println("E value = " + e);
		System.out.println("F value = " + f);
	}
	
	public static void main(String[] args) {
		SwapValues obj = new SwapValues();
		obj.getValue(20, 10);		
	}
}
