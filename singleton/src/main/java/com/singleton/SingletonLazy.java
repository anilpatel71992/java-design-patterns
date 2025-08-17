package com.singleton;

public class SingletonLazy {

	private static SingletonLazy instance;
	
	private SingletonLazy() {
		System.out.println("Singleton lazy is Instantiated.");
	}
	
	public static SingletonLazy getInstance() {
		System.out.println("Singleton lazy, Calling get Instance");
		if(instance == null) {
			instance = new SingletonLazy();
		}
		return instance;
	}
}
