package com.client;

import com.entity.Laptop;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class Test2 {

    public static void main(String[] args) {
        Configuration configuration = new Configuration().configure();
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

//        String hql = "from Laptop";
//        Query<Laptop> query = session.createQuery(hql);
//        List<Laptop> resultList = query.getResultList();
//
//        resultList.forEach(l->{
//            System.out.println(l.getId() + " " + l.getModel() + " " + l.getPrice());
//        });
//
//        System.out.println("Data fetched");

//        String hql = "from Laptop where id = 102";
//        Query<Laptop> query = session.createQuery(hql);
//        Laptop singleResult = query.getSingleResult();
//        System.out.println(singleResult);

//        String hql = "update Laptop set price = 150000 where id = 102";
//        Query query = session.createQuery(hql);
//        query.executeUpdate();
//        System.out.println("Successfully updated");

        String hql = "delete from Laptop where id = 102";
        Query query = session.createQuery(hql);
        query.executeUpdate();
        System.out.println("Successfully deleted");
    }
}
