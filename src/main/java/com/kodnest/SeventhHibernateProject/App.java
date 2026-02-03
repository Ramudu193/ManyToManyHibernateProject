package com.kodnest.SeventhHibernateProject;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Club c1 = new Club("CollegeRadio");
        Club c2 = new Club("CollegeSports");
        Club c3 = new Club("CollegeNSS");

        Student s1 = new Student("Omkar", "om@gmail.com");
        Student s2 = new Student("Prahllad", "prahllad@gmail.com");

        Set<Club> set1 = new HashSet<>();
        set1.add(c1);
        set1.add(c2);

        Set<Club> set2 = new HashSet<>();
        set2.add(c2);
        set2.add(c3);

        s1.setClubs(set1);
        s2.setClubs(set2);

        session.persist(s1);
        session.persist(s2);

        tx.commit();
        session.close();
        factory.close();

        System.out.println("Hibernate created all tables and inserted data successfully");
    }
}
