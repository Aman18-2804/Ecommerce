package com.client;

import com.entity.Address;
import com.entity.Studnent;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import javax.rmi.CORBA.StubDelegate;

public class Test {

    public static void main(String[] args) {
        Configuration configuration = new Configuration().configure();

        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Address address = new Address();
        address.setCity("Indore");
        address.setState("MP");

        Studnent studnent = new Studnent();
        studnent.setStudName("Sanket");
        studnent.setStudSubj("Java");
        studnent.setAddress(address);

        address.setStudnent(studnent);

        session.save(address);
        session.save(studnent);
        transaction.commit();
        session.close();

        System.out.println("Data Inserted");
    }

}
