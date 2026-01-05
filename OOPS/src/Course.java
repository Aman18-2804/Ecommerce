public class Course {

    String name; //Default value is null

    int duration; //Default value is 0

    //Default Constructor =>

//    Course()
//    {
//        System.out.println("Constructor called .....");
//    }

    //para : It is used for restrict object creation

    Course(String name,int duration)   // String name is a local variable
    {
        System.out.println(name);
        this.name = name; //This keyword points the current object/instance //Instance = Local
        //here we set the current instance value to the local variable by a assignment operator using this keyword.
        this.duration = duration;
        System.out.println("Para Constructor called .....");
    }
    public static void main(String[] args) {
        System.out.println("before object creation ");
        Course c = new Course("Java",4);
        //  c.name = "Java Full Stack";
//        System.out.println("after object creation ");
//        c.learn(c);
        Course c1 = new Course("Devops",4);
//        c1.name = "Devops";
//        c.learn(c1);

        //para
        Course c2 = new Course("DSA",3);

        System.out.println(c.name);
        System.out.println(c.duration);
        System.out.println(c1.name);
        System.out.println(c1.duration);
        System.out.println(c2.name);
        System.out.println(c2.duration);

    }
    void learn(Course c)
    {
        System.out.println("We are learning "+c.name);
    }

    void skills(Course c1)
    {
        System.out.println("We are learning "+c1.name);
    }
}
