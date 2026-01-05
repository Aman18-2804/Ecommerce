package SpringCoreP01;


import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;

public class App
{
    public static void main( String[] args )
    {
        System.out.println("Bean factory started");
//        BeanFactory factory = new XMLBeanFactory(new ClassPathResource("your beans.xml"));
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("Beans.cfg.xml");
        System.out.println("Bean file loaded");

        System.out.println("Sending request....");

        System.out.println("---------First call---------");
        Car car1 = context.getBean(Car.class);

        System.out.println("---------Second call---------");
        Car car2 = context.getBean(Car.class);

        System.out.println("Same car object ?"+(car1 == car2));

        System.out.println("---------First call---------");
        PetrolEngine p1 = context.getBean(PetrolEngine.class);

        System.out.println("---------Second call---------");
        PetrolEngine p2 = context.getBean(PetrolEngine.class);

        System.out.println("Same petrol engine object ?"+(p1 == p2));
//        car.drive();

    }
}
