package com.TeluskoSpring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Alien {
	
	@Value("34")
	private int age;
	
	@Autowired @Qualifier("Lap") // Here in qualifier, the name need to be the class name, but in lowercase
	private Computer comp; // Field Injection
	
//	Constructor injection
//	public Alien(Computer comp) {
//		this.comp = comp;
//		System.out.println("Constructor Injection is working");
//	}
	
	void build() {
		System.out.println("Hello Developers, we're working on an Awesome project");
		comp.compile();
	}

	public int getAge() { return age; }

	public void setAge(int age) { this.age = age; }

	public Computer getComp() {
		return comp;
	}

//	@Autowired // This is Setter Injection
	public void setComp(Computer comp) {
		this.comp = comp;
	}
}
