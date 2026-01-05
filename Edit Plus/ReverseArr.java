//Reverse array using loop
class ReverseArr 
{
	public static void main(String[] args) 
	{
		int[] arr = {1,2,3,4};
		int end = arr.length - 1;
		for (int i = end;i >= 0 ;i--)
		{
			System.out.println("print "+arr[i]);
		}
    }

}
