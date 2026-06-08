package com.prowings.hibernate.cache.firstlevelcache;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TestFirstLevelCache {

	public static void main(String[] args) {

		System.out.println("Main Started!!!");

		// Create session factory object

		Configuration configuration = new Configuration();
		configuration.configure("hibernate.cache.cfg.xml");

		SessionFactory sessionFactory = configuration.buildSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();

		
		Employee emp1 = new Employee();
		emp1.setName("Mrunali");
		emp1.setSalary(100000);
		
		Employee emp2 = new Employee();
		emp2.setName("Shri");
		emp2.setSalary(90000);
		
		
		session.persist(emp1);
		session.persist(emp2);
		
		Employee fetchedEmp = session.getReference(Employee.class, 1);
		System.out.println(fetchedEmp);
		
		System.out.println("====================================");
		
		Employee fetchedEmp2 = session.getReference(Employee.class, 1);
		System.out.println(fetchedEmp2);
		
		System.out.println("====================================");
		
		

		transaction.commit();
		session.close();
		
		Session session2 = sessionFactory.openSession();
		Transaction transaction2 = session2.beginTransaction();

        Employee fetchedStd3 = session2.getReference(Employee.class, 1);
		System.out.println(fetchedStd3);

		transaction2.commit();
		session2.close();
		
		sessionFactory.close();
		
		
		System.out.println("Main Ended!!!");

	}

}
