package com.practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaPracticeCode {

	// public abstract void getMoney();
	
	public JavaPracticeCode() { // overloading with constructors
		
	}

public JavaPracticeCode(int a) {
		
	}

public JavaPracticeCode(int a, int b) {
	
}
	
public JavaPracticeCode(double c) {
	
}

public JavaPracticeCode(String key, int b) {
	
}

	WebDriver driver = new ChromeDriver();
	static int a = 10; // global instance variable
	
	public void getSalary(int b) throws Exception {
		int c = 30;
		System.out.println("Hello, world!");
		Thread.sleep(4000);
		
		try { // only 1 try allowed
			Thread.sleep(3000); // checked compliation issue = InterruptedException
		} catch (InterruptedException e) { // multiple catches allowed
			e.printStackTrace();
		}
		
		try {
			System.out.println(2/0); // unchecked arithmetic exception, run time exception
		} catch (ArithmeticException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally { // only 1 allowed
			// need to always run to close or quit a function, may be optional
		}
				
		System.out.println(c);

		try {
			Thread.sleep(5000);
		} finally {
			driver.quit();
			System.exit(0);	
		}
				
		throw new Exception("It is too cold");
		


	}
	
	public void getSalary(int a, int b, double c, String key) {
		
	}
	
public void getSalary(String key, double c, int b, int a) { // position changes
		
	}
	
	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		JavaPracticeCode jpc = new JavaPracticeCode();
		jpc.getSalary(50);

	}

}
