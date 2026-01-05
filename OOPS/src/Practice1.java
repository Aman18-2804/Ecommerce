/**
 * Below class which based on the student class
 * i revise this concept
 */

public class Practice1 {
   String name;

   int age;

   Practice1()
   {
      this("Unknown",0);
   }

   Practice1(String name,int age)
   {
       this.name = name;
       this.age = age;
   }

    public static void main(String[] args) {
        Practice1 p = new Practice1();
        p.studentDetails();
//        p.hello(p);

        Practice1 p2 = new Practice1("Aman",21);
        p2.studentDetails();

//        p2.hello(p2);
    }

    void studentDetails()
    {
        System.out.println("name "+name + " age " + age);
        hello(this);
    }

    void hello(Practice1 p)
    {
        System.out.println("Hello " + p.name);
    }

}
