class EvenOdd 
{
	public static void main(String[] args) 
	{
		EvenOdd obj = new EvenOdd();
		obj.EvenOdd();
	}
	public void EvenOdd(){
		int[]  arr = {2, 3, 5, 6, 8};
		
	//print even number
		for (int i = 0;i < arr.length ;i++ )
		{
			if (arr[i] % 2 == 0)
			{
				System.out.println("Even numbers are =>"+arr[i]);
			}
			
		}
	//print odd number
		for (int i = 0;i < arr.length ;i++ )
		{
			if (arr[i] % 2 != 0)
			{
				System.out.println("Odd numbers are =>"+arr[i]);
			}
			
		}
		
	
	}
}
