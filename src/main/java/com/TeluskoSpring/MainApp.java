package com.TeluskoSpring;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
	public static void main(String[] args) {
		ConfigurableApplicationContext context = new ClassPathXmlApplicationContext("Spring.xml"); 
		
		Alien alien = context.getBean(Alien.class);
//		Alien alien = context.getBean(Alien.class); // Using separate class config
		
		alien.build();
		
		context.close();
	}
}
