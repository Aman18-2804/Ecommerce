package Injection_Demo;

public class App 
{
    public static void main( String[] args )
    {
//       Student student = new Student(new JavaFullStack());
//       Course course = new DSA();
//       student.setCourse(course);
        Student student = new Student();
        student.course = new DSA();
        student.study();

    }
}
