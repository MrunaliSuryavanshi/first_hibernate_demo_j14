package com.prowings.hibernate.cache.secondlevelcache;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TestSecondLevelCache {

    public static void main(String[] args) {

        System.out.println("Main started!!!");

        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cache.cfg.xml");

        SessionFactory sessionFactory = configuration.buildSessionFactory();

        // SESSION 1
        Session session1 = sessionFactory.openSession();
        Transaction tx1 = session1.beginTransaction();

        Student s1 = session1.get(Student.class, 1L);
        System.out.println("Session1 Student: " + s1);

        tx1.commit();
        session1.close();

        System.out.println("------------- NEW SESSION -------------");

        // SESSION 2
        Session session2 = sessionFactory.openSession();
        Transaction tx2 = session2.beginTransaction();

        Student s2 = session2.get(Student.class, 1L);
        System.out.println("Session2 Student: " + s2);

        tx2.commit();
        session2.close();

        sessionFactory.close();

        System.out.println("Main ended!!!");
    }
}