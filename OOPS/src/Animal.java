class Species
{
    void fly()
    {
        System.out.println("Flying");
    }
}

public class Animal extends Species {

    void eat()
    {
        System.out.println("Animal is eating");
    }

    void sound()
    {
        System.out.println("making sound terrr terre");
    }

    @Override
    void fly() {
        System.out.println("Not Supported");
    }
}

class Dog extends Animal
{
    @Override
    void sound() {
        System.out.println("Bark");
    }
}

class Cat extends Animal
{
    @Override
    void sound() {
        System.out.println("meao meao....");
    }
}
