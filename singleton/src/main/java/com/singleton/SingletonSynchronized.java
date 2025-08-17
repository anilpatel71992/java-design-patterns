package com.singleton;

public class SingletonSynchronized {

	private static SingletonSynchronized instance;
	
	private SingletonSynchronized() {
		System.out.println("Singleton synchronized is Instantiated.");
	}
	
	public static synchronized SingletonSynchronized getInstance() {
		System.out.println("Singleton synchronized, Calling get Instance");
		if(instance == null) {
			instance = new SingletonSynchronized();
		}
		return instance;
	}
}
