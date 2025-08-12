package com.hybernate;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class Main {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.setRollNo(002);
        s1.setsAge(12);
        s1.setsName("Akash Muruganantham");


//        Configuration cfg = new Configuration();
//        cfg.addAnnotatedClass(com.hybernate.Student.class);
//        cfg.configure("hibernate.cfg.xml");
        SessionFactory sf = new Configuration().addAnnotatedClass(com.hybernate.Student.class).configure().buildSessionFactory();
        Session session = sf.openSession();

        Transaction transaction = session.beginTransaction();
        session.persist(s1);
        transaction.commit();
        session.close();
        sf.close();

        System.out.println(s1);

        }
    }
