class RotateArray 
{
	public static void main(String[] args) 
	{
		int[] arr = {10, 20, 30, 40};
        int last = arr[arr.length-1];
		for (int i = arr.length - 1 ;i > 0 ;i-- )
		{
			arr[i] = arr[i-1];//shift right to left 
		}
		
		arr[0] = last;
		
		for (int i = 0;i < arr.length ;i++ )
		{
			System.out.println(arr[i]);
		}
		
		
	}
}
