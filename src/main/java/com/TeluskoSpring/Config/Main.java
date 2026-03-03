package com.TeluskoSpring.Config;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

	public static void main(String[] args) {
		Student s1 = new Student();
		Laptop lap1 = new Laptop();
		lap1.setLapName("ASUS");
		lap1.setModel("ROG");
		lap1.setRam(512);
		lap1.setGraphicsCard("Nvidia RTX 3090`");
		
		s1.setNumber(833361);
		s1.setName("Wade Wilson");
		s1.setId(13);
		s1.setLaptop(lap1);
		
//		Student s2 = null;
				
		SessionFactory sf = new Configuration()
				.addAnnotatedClass(com.TeluskoSpring.Config.Student.class)
				.configure()
				.buildSessionFactory();
		Session session = sf.openSession();
		Transaction trans = session.beginTransaction(); // This is only needed when doing modifications in the database          
		
//		session.save(s1);
//		session.persist(s1);

//		s2 = session.get(Student.class, 12);
		
//		session.merge(s1); // To update or insert  a record in the table.
		
		session.get(Student.class, 13);
		
//		session.remove(s1); // To delete a record from the table.
		
		trans.commit();
		session.close();
		sf.close();
		
		System.out.println(s1);
	}
}
