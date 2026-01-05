class IncrementDec 
{
	public static void main(String[] args) 
	{
		/*
		int a = 2;
		a++;//3 post increment
		++a;//4 pre increment
		System.out.println(a);
		*/
		int c = 6;
		int res = c++ + ++c + ++c + c++ + ++c;
		System.out.println(c);
		System.out.println(res);
		
		int a = -6;
		int r = a++ + --a + a-- + ++a;
		System.out.println(a);
		System.out.println(r);
		
	}
}
