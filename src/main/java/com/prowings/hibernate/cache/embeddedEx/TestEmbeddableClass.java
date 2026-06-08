package com.prowings.hibernate.cache.embeddedEx;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TestEmbeddableClass {

	public static void main(String[] args) {
		
		System.out.println("Main Started!!!");
		
		// Create session factory object 
		
		Configuration configuration = new Configuration();
		configuration.configure("hibernate_manytomanyUni.cfg.xml");
		
		SessionFactory sessionFactory = configuration.buildSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		
		Address addr = new Address();
		addr.setCity("Kolhapur");
		addr.setState("Maharashtra");
		addr.setZip(216408);
		
		Employee emp = new Employee();
		emp.setName("Mrunali");
		emp.setAddress(addr);
	
		session.persist(emp);
 		
		transaction.commit();
		session.close();
		sessionFactory.close();
		
		System.out.println("Main Ended!!!");
		
	}

}
