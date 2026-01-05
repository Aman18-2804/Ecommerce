public class Car {

    //fields/attributes properties

    String color;

    String brand;

    int speed; //Instance Variable

    //behavior / methods /Actions

    public static void main(String[] args)
    {
        Car car1 = new Car(); //object
        car1.speed = 345;
        car1.run();
       // car1.speed = 345;
    }
    public void run()
    {
        System.out.println("Car is running at speed " +speed);
    }
}
