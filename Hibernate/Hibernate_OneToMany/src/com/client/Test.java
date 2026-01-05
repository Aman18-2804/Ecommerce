package com.client;

import com.entity.Address;
import com.entity.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class Test {

    public static void main(String[] args) {
        Configuration configuration = new Configuration().configure();

        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

//        Address address = new Address();
//        address.setCity("Indore");
//        address.setState("MP");

      Address address1 =  Address.builder().city("Nagpur").state("Maharashtra").build();
      Address address2 =  Address.builder().city("Nagpur").state("UP").build();
      Address address3 =  Address.builder().city("Nagpur").state("MP").build();

        List<Address> listOfAddress = new ArrayList<>();
        listOfAddress.add(address1);
        listOfAddress.add(address2);
        listOfAddress.add(address3);

       Student student =  Student.builder().name("jatin").collegeName("MIT").address(listOfAddress).build();
        session.save(student);
        transaction.commit();
        session.close();
      System.out.println("Data Inserted");
    }

}
