class SecondMax 
{
	public static void main(String[] args) 
	{
		int[] arr = {5, 3, 8, 6};
		
		int max = 0;
		for (int i = 0;i<arr.length ;i++ )
		{
			if (arr[i] > max)
			{
				max = arr[i];
			}
			
			else
				continue;
		}
		
		int second = 0;
		//second largest
		for (int i = 0;i<arr.length ;i++ )
		{
			if(arr[i] > second && arr[i]!=max)
				{
					second = arr[i];
				}
				
				else
					continue;
		}
		
		System.out.println("Second largest element is :"+second);
	}
}
