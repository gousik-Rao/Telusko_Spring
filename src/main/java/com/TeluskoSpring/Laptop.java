package com.TeluskoSpring;

import org.springframework.stereotype.Component;

@Component("Lap")
public class Laptop implements Computer{

	public Laptop() {
		System.out.println("Laptop Object Created");
	}

	@Override
	public void compile() {
		System.out.println("Coding in Laptop");
	}

}
