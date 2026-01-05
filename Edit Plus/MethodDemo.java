class MethodDemo
{
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");
		
		MethodDemo m1 = new MethodDemo();
		m1.greet();//Method Calling
		
		MethodDemo m2 = new MethodDemo();
		m1.greet();//Method Calling
		
		m1.displayName("Rahul","m1");
		m2.displayName("simran","m2");

		 //String res = m1.OtpGen();
		// System.out.println("OTP is :"+res);
		System.out.println("OTP is :"+m1.OtpGen());
		
		int sumValue=m1.sum(10,10);
		System.out.println("OTP is :"+sumValue);
		
	}
	
	//type-1 =>No parameter,no return
	
	public void greet()
		{
			System.out.println("Good Morning.....");
		}
		
	//type-2 =>with parameter,no return	
	
	public void displayName(String name,String method)
	{
		System.out.println("Hello"+name + "-"+method);
	}
	
	//type-3 =>no parameter but return	
	
	/*
	because void has no return type then if we want to perform return operation then
	we use variable that holds the return value
	
	public void OtpGen()
	{
		return 768946;
	}
	
	*/
	public String OtpGen()
	{
		return "768946";
	}
	
	//type-4 =>with parameter and  return	
	
	public int sum(int a,int b)
	{
		return (a+b);
	}
	
}
