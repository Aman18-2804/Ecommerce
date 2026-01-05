public class Student {

    String name;

    int age;

    String course;

    Student()
    {
       this("unknown",0);//here,This constructor calls the reference parametrized constructor
    }

    Student(String name,int age)
    {
        this.name = name;
        this.age = age;
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.StudentDetails();

        Student s2 = new Student("Ayush",8);
        s2.StudentDetails();
//        s2.Hello(s2);

    }

    void StudentDetails()
    {
        System.out.println("name :"+name + "Age :"+age);
        Hello(this);//This will  represent as default constructor
    }

    void Hello(Student s)
    {
        System.out.println("Hello "+s.name);
    }
}
