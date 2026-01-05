package Hibernate_Maven;


import com.entity.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App
{
    public static void main( String[] args )
    {
        Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        //save
//        Student student = new Student(102,"Sanket","Nagpur");
//        session.save(student);
//        transaction.commit();
//        session.close();
//        System.out.println("Data inserted");

        //get Operation
//        Student student = session.get(Student.class,101);
//        System.out.println(student.getId() + " " + student.getCity() + " " + student.getName());

        //load operation
//        Student student = session.load(Student.class,101);
//        System.out.println(student.getId() + " " + student.getCity() + " " + student.getName());

        //update
        //first we get the data
//        Student student = session.get(Student.class,101);
//        student.setCity("Pune");
//        session.update(student);
//        transaction.commit();

        //delete
        //first we get the data
        Student student = session.get(Student.class,101);
        session.delete(student);
        transaction.commit();
        System.out.println("Deleted successfully");
    }
}
