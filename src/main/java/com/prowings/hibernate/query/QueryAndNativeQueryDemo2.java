package com.prowings.hibernate.query;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class QueryAndNativeQueryDemo2 {

	public static void main(String[] args) {

		System.out.println("Main Started!!!");

		// Create Session Factory object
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

		Query<Student> stdQuery = session.createNativeQuery("Select * from Student where subject = :c", Student.class);
		stdQuery.setParameter("c", "Math");
		stdQuery.setCacheable(true);
		List<Student> stdList = stdQuery.list();

		for (Student s : stdList) {
			System.out.println(s.getId());
			System.out.println(s.getName());
			System.out.println(s.getSubject());
			System.out.println("------------------------");
		}
		
		
		Query<Student> stdQuery2 = session.createNativeQuery("Select * from Student where subject = :c", Student.class);
		stdQuery2.setParameter("c", "Math");
		stdQuery2.setCacheable(true);
		List<Student> stdList1 = stdQuery2.list();

		for (Student s : stdList1) {
			System.out.println(s.getId());
			System.out.println(s.getName());
			System.out.println(s.getSubject());
			System.out.println("------------------------");
		}
		
		System.out.println("+++++++++++++++++++++++++++++++");
		
		transaction.commit();
		session.close();
		
		Session session2 = sessionFactory.openSession();
		Transaction transaction2 = session2.beginTransaction();
		
		Query<Student> stdQuery3 = session2.createNativeQuery("Select * from Student where subject = :c", Student.class);
		stdQuery3.setParameter("c", "Math");
		stdQuery3.setCacheable(true);
		List<Student> stdList2 = stdQuery3.list();

		for (Student s : stdList2) {
			System.out.println(s.getId());
			System.out.println(s.getName());
			System.out.println(s.getSubject());
			System.out.println("------------------------");
		}
		
		transaction2.commit();
		session2.close();
		sessionFactory.close();

		System.out.println("Main Ended!!!");

	}

}
