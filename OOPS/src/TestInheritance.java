public class TestInheritance {

    public static void main(String[] args) {
        Animal animal = new Animal();
        animal.eat();
        animal.sound();
        animal.fly();

        Dog dog = new Dog();
        dog.eat();
        dog.sound();
        dog.fly();

        Cat cat = new Cat();
        cat.eat();
        cat.sound();
        cat.fly();
        Animal a = new Dog();
        a.sound();



//        Dog d = new Animal();
//        d.sound();
    }
}
