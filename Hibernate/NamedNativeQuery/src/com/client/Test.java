package com.client;

import com.entity.Laptop;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.NativeQuery;

import java.util.List;


public class Test {

    public static void main(String[] args) {

        Configuration configuration = new Configuration().configure();
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        //save data
//        NativeQuery<Laptop> nq = session.getNamedNativeQuery("InsertData");
//        nq.executeUpdate();

//        System.out.println("Data successfully inserted");

        //getAll

//        NativeQuery<Laptop> nq = session.getNamedNativeQuery("getAll");
//        List<Laptop> list = nq.list();
//        System.out.println(list);
//        System.out.println("Data fetched successfully");

        //update

//        NativeQuery<Laptop> nq = session.getNamedNativeQuery("updateData");
//        nq.executeUpdate();
//        System.out.println("Updated successfully ");

        //delete
        NativeQuery<Laptop> nq = session.getNamedNativeQuery("deleteData");
        nq.executeUpdate();
        System.out.println("deleted successfully ");




    }
}
