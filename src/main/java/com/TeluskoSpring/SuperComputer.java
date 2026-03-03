package com.TeluskoSpring;

import org.springframework.stereotype.Component;

@Component
public class SuperComputer implements Computer{

	public SuperComputer() {
		System.out.println("Super Computer");
	}
	
	@Override
	public void compile() {
		
	}

}
