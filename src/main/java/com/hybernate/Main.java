package com.hybernate;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class Main {
    public static void main(String[] args) {

        Student s1 = new Student();
//        s1.setRollNo(002);
//        s1.setsAge(23);
//        s1.setsName("Akash Muruganantham");


//        Configuration cfg = new Configuration();
//        cfg.addAnnotatedClass(com.hybernate.Student.class);
//        cfg.configure("hibernate.cfg.xml");
        SessionFactory sf = new Configuration().addAnnotatedClass(com.hybernate.Student.class).configure().buildSessionFactory();
        Session session = sf.openSession();
        s1= session.get(Student.class, 1);
//        s1 = session.get(Student.class, 2);  getting  the data
//          session.merge(s1);  updating the data
        session.remove(s1);    //deleting the account
        Transaction transaction = session.beginTransaction();
//        session.persist(s1);  saving data
        transaction.commit();
        session.close();
        sf.close();

        if (s1 == null) {
            System.out.println("id is not available here...");
        }else
        System.out.println(s1.getRollNo());

        }
    }
