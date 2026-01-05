package com.client;
import com.entity.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Test {

    public static void main(String[] args) {

        Configuration configuration = new Configuration().configure();
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

//        Employee employee = new Employee(101,"Aman",150000);
//
//        //save operation
//
//        session.save(employee);
//        System.out.println("Data Inserted");

        //update

//        Employee employee = session.get(Employee.class,101);
//        employee.setSalary(80000);
//        session.update(employee);
//        transaction.commit();
//        System.out.println("Data updated");

        //delete
//        Employee employee = session.get(Employee.class,101);
//        session.delete(employee);
//        transaction.commit();
//        System.out.println("Data deleted");

        //get

        Employee employee = session.get(Employee.class,102);
        System.out.println(employee.getEmpId() + " " +employee.getEmpName() + " " + employee.getSalary());
        System.out.println("Data fetched");

    }
}
