package com.TeluskoSpring;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("Desk") @Primary @Scope("Prototype")
public class Desktop implements Computer{

	public Desktop() {
		System.out.println("Desktop Object");
	}

	@Override
	public void compile() {
		System.out.println("Coding in Desktop");
	}

}
