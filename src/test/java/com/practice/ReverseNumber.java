package com.practice;

public class ReverseNumber {
	
	public void getValue(int a) {
		System.out.println("Before reverse = " + a);
		int reverseNumber = 0;
		
		while (a > 0) {
			reverseNumber = reverseNumber * 10 + a % 10;
			a = a / 10;
		}
		
		System.out.println("After reverse = " + reverseNumber);
	}
	
	public static void main(String[] args) {
		ReverseNumber obj = new ReverseNumber();
		obj.getValue(789);
	}
}
