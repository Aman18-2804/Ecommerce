class Continue 
{
	public static void main(String[] args) 
	{
		/*
		for (int i = 1;i <= 10 ;i++ )
		{
			if (i == 5)
			{
				continue;//it is used for skipping
			}
			System.out.println("Hello World! :"+i);
		}
		*/
		//hw
		//given:1 2 3 4 5 6 7 8 9 10 //output:1 3 5 7 9 without using even odd technique
		for (int i = 1;i <= 10 ;i++ )
		{
			//It is called even odd technique
			/*
			if (i % 2 == 0)
			{
				continue;
			}
			*/
			//this is without even odd technique
			System.out.println("Print odd :"+i);
			 i++;
			 continue;
		}
	}
}
