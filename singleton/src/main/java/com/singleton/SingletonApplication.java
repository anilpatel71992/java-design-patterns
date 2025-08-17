package com.singleton;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SingletonApplication {

	public static void main(String[] args) {
		SingletonLazy singletonLazy1 = SingletonLazy.getInstance();
		System.out.println("singletonLazy1: "+singletonLazy1.hashCode());
		SingletonLazy singletonLazy2 = SingletonLazy.getInstance();
		System.out.println("singletonLazy2: "+singletonLazy2.hashCode());
		
		System.out.println("-----------------------------------------");
		
		SingletonEarly singletonEarly1 = SingletonEarly.getInstance();
		System.out.println("singletonEarly1: "+singletonEarly1.hashCode());
		SingletonEarly singletonEarly2 = SingletonEarly.getInstance();
		System.out.println("singletonEarly2: "+singletonEarly2.hashCode());

		System.out.println("-----------------------------------------");
		
		SingletonSynchronized singletonSynchronized1 = SingletonSynchronized.getInstance();
		System.out.println("singletonSynchronized1: "+singletonSynchronized1.hashCode());
		SingletonSynchronized singletonSynchronized2 = SingletonSynchronized.getInstance();
		System.out.println("singletonSynchronized2: "+singletonSynchronized2.hashCode());
	}

}
