package com.jspider;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.w3c.dom.ls.LSOutput;

public class ConnectionTest {
    public static void main(String[] args) {
        System.out.println("Program Starts...");

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        session.close();
        System.out.println("Session Closed.");
        sessionFactory.close();
        System.out.println("SessionFactory Closed.");







        System.out.println("Program Ends...");
    }
}
