package com.singleton;

public class SingletonEarly {

	private static SingletonEarly instance = new SingletonEarly();
	
	private SingletonEarly() {
		System.out.println("Singleton early is Instantiated.");
	}
	
	public static SingletonEarly getInstance() {
		System.out.println("Singleton early, Calling get Instance");
		return instance;
	}
}
