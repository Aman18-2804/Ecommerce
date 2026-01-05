/**
 * Here we define a constructor of course
 */

public class Constructor {

    int duration;
    String name;

//    Constructor() //default constructor
//    {
//        System.out.println("Constructor called");
//    }

    Constructor(String name,int duration) //default constructor
    {

        System.out.println(name);
        this.name = name;
        this.duration = duration;
        System.out.println("ParaConstructor called");
    }

    public static void main(String[] args) {
        System.out.println("before object create");
        Constructor course = new Constructor("java",4);
//        course.name = "Java full Stack";
//        System.out.println("After object creation");
//        course.learn(course);

        Constructor course2 = new Constructor("DSA",3);
//        course2.name = "Devops";
//        course2.learn(course2);

        //para
        Constructor course3 = new Constructor("Devops",5);

        System.out.println(course.name);
        System.out.println(course.duration);
        System.out.println(course2.name);
        System.out.println(course2.duration);
        System.out.println(course3.name);
        System.out.println(course3.duration);


    }

    public void learn(Constructor c)
    {
        System.out.println("We are learning "+c.name);
    }
}
