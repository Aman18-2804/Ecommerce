public class Car {

//    Engine engine = new Engine();
    Engine engine = new DieselEngine();

    public void drive()
    {
        engine.start();
        System.out.println("Car is moving");
    }
}
