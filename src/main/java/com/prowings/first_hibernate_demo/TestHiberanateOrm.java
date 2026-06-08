package com.prowings.first_hibernate_demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TestHiberanateOrm {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		System.out.println("Main started!!!");
		
		// Create Session Factory Object
		
		Configuration configuration = new Configuration();
		configuration.configure("hibernate.cfg.xml");
		
		SessionFactory sessionFactory = configuration.buildSessionFactory();
		
		Session session = sessionFactory.openSession();
		
		Transaction transaction = session.beginTransaction();
		
		Student student = new Student();
		
		student.setName("Mrunali");
		student.setAddress("Kolhapur");
		
		session.persist(student);
		
		transaction.commit();
		
		session.close();
		
		sessionFactory.close();
		System.out.println("Main ended!!!");
		
	}

}
