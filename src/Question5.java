
public class Question5 
{
	public static void main(String[] args) 
	{
		int arr[] = {1,2,3,4,5,6,7};
		int count = 1;
		int max = arr[0];
		
		for(int i=1;i<arr.length;i++)
		{
			if(arr[i]>arr.length)
			{
				max = arr[i];
				count++;
			}
		}
	}

}
