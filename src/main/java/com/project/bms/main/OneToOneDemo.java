package com.project.bms.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class OneToOneDemo {
    static SessionFactory sessionFactory;

    static {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.bms.cfg.xml");

        SessionFactory sessionFactory = cfg.buildSessionFactory();
    }




public static  void AddAdress() {

    Session session = sessionFactory.openSession();

    Transaction transaction = session.beginTransaction();

    Auditorium auditorium = new Auditorium();
    Address address = new Address();

    auditorium.setName("Auditorium 1");
//    auditorium.setSeatRows(30);
//    auditorium.setSeatCol(5);
//
//    address.setArea("gandhi");
//    address.setCity("hangzhou");
//    address.setStreet("hangzhou");
//    address.setPincode("123456");
//
//
//    auditorium.setAddress(address);

    session.persist(auditorium);

    transaction.commit();

    session.close();

}

public  static  void getAuditoriumDetails() {
        Session session = sessionFactory.openSession();

            System.out.println("Finding Auditorium Details....");

        Transaction transaction = session.beginTransaction();
        Auditorium auditorium = session.find(Auditorium.class, 1);

            System.out.println();

            System.out.println("===============Aauditorium Details===============");
            System.out.println("ID  : " + auditorium.getId());
            System.out.println("Name : " + auditorium.getName());
            System.out.println("Seat rows : " + auditorium.getSeatRows());
//            System.out.println("Seat col : " + auditorium.getSeatCol());
//
//
//            System.out.println("Street  :"+auditorium.getAddress().getStreet());
//            System.out.println("Area :"+auditorium.getAddress().getArea());
//            System.out.println("City  :"+auditorium.getAddress().getCity());
//            System.out.println("State :"+auditorium.getAddress().getState());
//            System.out.println("Pincode : "+auditorium.getAddress().getPincode());

            System.out.println("================Auditorium Details===============");
            System.out.println();
            transaction.commit();
            session.close();

        }

        public static void getAddressDetails() {
        Session session = sessionFactory.openSession();

        System.out.println("Finding Address Details....");

        Transaction transaction = session.beginTransaction();

        Address address = session.find(Address.class, 1);

            System.out.println();
            System.out.println("===============Address  Details===============");
//            System.out.println("ID  : " + address.getId());
//            System.out.println("Street  : " + address.getStreet());
//            System.out.println("City  : " + address.getCity());
//            System.out.println("State : " + address.getState());
//            System.out.println("Pincode : "+address.getPincode());

            System.out.println("===============Address  Details===============");
            System.out.println();

        }
    public static void main(String[] args) {
        System.out.println("Program starts...");
        AddAdress();

        System.out.println("Program ends...");
    }

}
