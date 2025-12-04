package com.jspider;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ConnectionDemo {
    public static void main(String[] args) {
        System.out.println("Program Starts..");

        //load configuration
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        //build session factory
        SessionFactory sessionFactory = cfg.buildSessionFactory();
        System.out.println("SessionFactory Created.");

        //gst session from sessionfactory
        Session session = sessionFactory.openSession();
        System.out.println("Session Created.");

        //close session
        session.close();
        System.out.println("Session Closed.");
        //close sessionfactory
        sessionFactory.close();
        System.out.println("SessionFactory Closed.");

        System.out.println("Program Ends..");

    }
}
