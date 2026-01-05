class FrequencyCount 
{
	public static void main(String[] args) 
	{
		int[] arr = {1, 2, 1, 3, 2, 1};
		boolean[] visited = new boolean[arr.length];
		for (int i = 0;i < arr.length ;i++ )
		{
			if (visited[i])
			{
				continue;//skip already visited elements
			}
			int count = 1;
			for (int j = i + 1;j < arr.length ;j++ )
			{
				if (arr[i]==arr[j])
				{
					count = count + 1;
					visited[j] = true;//marks as visited elements
				}
				else
					continue;
			}
			
			System.out.println(arr[i] + ":" + count);
		}
	}
}
