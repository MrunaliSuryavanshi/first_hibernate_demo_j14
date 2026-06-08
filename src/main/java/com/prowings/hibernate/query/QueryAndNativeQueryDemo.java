package com.prowings.hibernate.query;


import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class QueryAndNativeQueryDemo {

	public static void main(String[] args) {

		 System.out.println("Main Started!!!");
		 
		//Create Session Factory object
			Configuration configuration = new Configuration();
			configuration.configure("hibernate.cache.cfg.xml");
			
			SessionFactory sessionFactory = configuration.buildSessionFactory();

			Session session = sessionFactory.openSession();
			Transaction transaction = session.beginTransaction();
			
		
//			Student s1 = new Student();
//			s1.setName("Mrunali");
//			s1.setSubject("Math");
//			
//			Student s2 = new Student();
//			s2.setName("Ram");
//			s2.setSubject("Science");
//			
//			session.persist(s1);
//			session.persist(s2);
			
//			Query<Student> stdQuery = session.createQuery("from Student", Student.class);
			
			// This is HQL query 
//			Query<Student> stdQuery = session.createQuery("from Student where subject= :c", Student.class);
			
			
			//This is SQL
//			Query<Student> stdQuery = session.createNativeQuery("Select * from Student where subject = :c", Student.class);
//			stdQuery.setCacheable(true);
			
			Query<Student> stdQuery = session.createNamedQuery("findAll", Student.class);
			
//			stdQuery.setParameter("c", "Math");
			
			List<Student> stdList = stdQuery.list();
			
			for(Student s : stdList) {
				System.out.println(s.getId());
				System.out.println(s.getName());
				System.out.println(s.getSubject());
				System.out.println("------------------------");
			}
			
			
			transaction.commit();
			session.close();
			sessionFactory.close();
		 
		 System.out.println("Main Ended!!!");
		 
		
	}

}
