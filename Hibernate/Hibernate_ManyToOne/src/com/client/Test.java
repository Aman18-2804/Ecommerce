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

        Student student = new Student();
        student.setName("Amar");
        student.setCollegeName("VIT");

        Address address1 = Address.builder().city("surat").state("Gujrat").student(student).build();
        Address address2 = Address.builder().city("indore").state("MP").student(student).build();
        Address address3 = Address.builder().city("Lucknow").state("UP").student(student).build();

        List<Address> listOfAddress = new ArrayList<>();
        listOfAddress.add(address1);
        listOfAddress.add(address2);
        listOfAddress.add(address3);

        student.setAddress(listOfAddress);
        session.save(address3);
        transaction.commit();
    }

}
