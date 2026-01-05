package SpringCoreP01;


import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;

public class App
{
    public static void main( String[] args )
    {
        System.out.println("Bean factory started");
//        BeanFactory factory = new XMLBeanFactory(new ClassPathResource("your beans.xml"));
        ApplicationContext context = new ClassPathXmlApplicationContext("Beans.cfg.xml");
        System.out.println("Bean file loaded");

        System.out.println("Sending request....");
        Car car = context.getBean(Car.class);
        car.drive();

    }
}
