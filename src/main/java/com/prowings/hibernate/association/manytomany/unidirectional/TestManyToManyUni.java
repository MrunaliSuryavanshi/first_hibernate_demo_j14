package com.prowings.hibernate.association.manytomany.unidirectional;

import java.util.Arrays;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TestManyToManyUni {
	
	public static void main(String[] args) {
		
		System.out.println("Main Started!!!");
		
		// Create session factory object 
		
				Configuration configuration = new Configuration();
				configuration.configure("hibernate_manytomanyUni.cfg.xml");
				
				SessionFactory sessionFactory = configuration.buildSessionFactory();
				Session session = sessionFactory.openSession();
				Transaction transaction = session.beginTransaction();
				
				Course c1 = new Course();
				c1.setName("Java");
				
				Course c2 = new Course();
				c2.setName("Python");
				
				Student s1 = new Student();
				s1.setName("Mrunali");
				s1.setCourses(Arrays.asList(c1, c2));
				
				Student s2 = new Student();
				s2.setName("Ajit");
				s2.setCourses(Arrays.asList(c1));
			
				
				
				session.persist(c1);
				session.persist(c2);
				
				session.persist(s1);
				session.persist(s2);
				
				
				transaction.commit();
				session.close();
				sessionFactory.close();
		
		System.out.println("Main Ended!!!");
		
	}

}
