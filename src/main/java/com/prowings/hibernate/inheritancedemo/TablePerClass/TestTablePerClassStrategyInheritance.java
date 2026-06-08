package com.prowings.hibernate.inheritancedemo.TablePerClass;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TestTablePerClassStrategyInheritance {

	public static void main(String[] args) {

		System.out.println("Main Started!!!");

		// Create session factory object

		Configuration configuration = new Configuration();
		configuration.configure("hibernate.inheritance.cfg.xml");

		SessionFactory sessionFactory = configuration.buildSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();

		Person p = new Person("Mrunali");
		session.persist(p);

		Employee e = new Employee("Shri", 90000);
		session.persist(e);

		Student s = new Student("Niraj", "Java");
		session.persist(s);

		Employee fetchedEmp = session.get(Employee.class, 2);

		System.out.println("Fetched Employee id : " + fetchedEmp.getId());
		System.out.println("Fetched Employee name : " + fetchedEmp.getName());
		System.out.println("Fetched Employee salary : " + fetchedEmp.getSalary());

		transaction.commit();
		session.close();
		sessionFactory.close();
		
		
		System.out.println("Main Ended!!!");

	}

}
