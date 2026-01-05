class Student 
{
	//Instance 
	//String name = "Aman";
	//int age = 21;
	//non-static variable name cannot be referenced from a static context then we have
	// to use static variable
	//Note:If we want to use instance variable without use static keyword inside the static
	// block/area then we have to use the object//static String name = "Aman";
	//static int age = 21;
	String name = "Aman";
	int age = 21;
	static String course = "Java";
	public static void main(String[] args) 
	{
		//Local
		String course = "Java";
		Student s = new Student();
		System.out.println("My name is : "+s.name);
		System.out.println("My age is : "+s.age);
		//System.out.println("My course is : "+course);
		//System.out.println("My course is : "+Student.course);
		System.out.println("My course is : "+s.course);
		
		//if i want to change the name
		s.name = "Anuj";
		s.course = "DSA";
		System.out.println("My name is : "+s.name);
		System.out.println("My course is : "+s.course);
		
		System.out.println("------------------------------------");
		Student s1 = new Student();
		System.out.println("My name is : "+s1.name);
		System.out.println("My age is : "+s1.age);
		System.out.println("My course is : "+s1.course);
		s1.name = "Ankit";
		System.out.println("------------------------------------");
		s.display();
		s1.display();
	}
	
	public void display()
		{
			String name = "Arth";
			System.out.println("Nmae : "+name);
		}
}
