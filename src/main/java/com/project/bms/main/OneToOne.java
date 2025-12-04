package com.project.bms.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class OneToOne {
    private static SessionFactory sessionFactory = null;

    static {
        System.out.println("1.Load Configuration");
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.bms.cfg.xml");

        System.out.println("2.Create SessionFactory");
        sessionFactory = cfg.buildSessionFactory();
    }

    public static void SaveAudit(){
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.println("Creating Audi the Data");
        Auditorium ad = new Auditorium();
        ad.setName("Audi 1");
//        ad.setSeatCol(20);
        ad.setSeatRows(20);

        System.out.println("Creating Address the Data");
        Address ad1 = new Address();
//        ad1.setStreet("Street 1");
//        ad1.setCity("City 1");
//        ad1.setState("State 1");
//        ad1.setPincode(12);
//        ad1.setArea("Area 1");

        System.out.println("Linking Auditorium to Address");
//        ad1.setAddress(ad1);

        session.persist(ad);

        System.out.println("Audit and Address is Saved");
        tx.commit();
        session.close();
        System.out.println("Session Closed");

    }
    public static void deleteAudi(Long id)
    {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        System.out.println("Finding Audi data with id : "+id);
        Auditorium ad = session.find(Auditorium.class,id);
        session.remove(ad);
        System.out.println("Audi and Address deleted!!");
        transaction.commit();
        session.close();
        System.out.println("Session closed");
    }

    public static void getAudiDetails(Long id)
    {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        System.out.println("Finding Audi data with id : "+id);
        Auditorium ad = session.find(Auditorium.class,id);

        System.out.println(ad);

        transaction.commit();
        session.close();
        System.out.println("Session closed");
    }

    public static void main(String[] args) {
        Session s = sessionFactory.openSession();
        s.close();
        SaveAudit();
        //deleteAudi(1L);
        //getAudiDetails(2L);
        System.out.println("4.close session Factory");
        sessionFactory.close();

    }
}
