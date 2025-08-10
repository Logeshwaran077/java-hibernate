package com.hybernate;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class Main {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.setRollNo(001);
        s1.setsAge(14);
        s1.setsName("Logeshwaran Muruganantham");


        Configuration cfg = new Configuration();
        cfg.addAnnotatedClass(com.hybernate.Student.class);
        cfg.configure("hibernate.cfg.xml");
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction transaction = session.beginTransaction();
        session.save(s1);
        transaction.commit();

        System.out.println(s1);

        }
    }
