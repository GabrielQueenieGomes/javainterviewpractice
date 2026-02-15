package com.practice;

public class Singleton {
	private static Singleton instance = new Singleton();

    private Singleton() {
        // private constructor prevents object creation
    }

    public static Singleton getInstance() {
        return instance;
    }
}
