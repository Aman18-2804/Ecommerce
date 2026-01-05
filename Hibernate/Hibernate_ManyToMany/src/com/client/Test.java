package com.client;

import com.entity.Subject;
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

        Student s1 = Student.builder().name("Akash").city("Nagpur").build();
        Student s2 = Student.builder().name("Vikas").city("Nagpur").build();
        Student s3 = Student.builder().name("Deepak").city("Nagpur").build();

        List<Student> listOfStudent = new ArrayList<>();
        listOfStudent.add(s1);
        listOfStudent.add(s2);
        listOfStudent.add(s3);

        Subject c1 = Subject.builder().subjectName("Math").students(listOfStudent).build();
        Subject c2 = Subject.builder().subjectName("English").students(listOfStudent).build();
        Subject c3 = Subject.builder().subjectName("History").students(listOfStudent).build();

        List<Subject> listOfSubject = new ArrayList<>();
        listOfSubject.add(c1);
        listOfSubject.add(c2);
        listOfSubject.add(c3);

        s1.setSubjects(listOfSubject);

        session.save(c3);
        transaction.commit();
        session.close();

        System.out.println("Data saved");


    }
}
