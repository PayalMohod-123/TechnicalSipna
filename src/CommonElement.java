
public class CommonElement 
{
	public static void main(String[] args) 
	{
		int arr1[] = {1,2,3,4,5,6,7,8};
		int arr2[] = {5,6,7,8,9,10,11,12};
		
		for(int i=0;i<arr1.length;i++)
		{
			for(int j=0;j<arr2.length;j++)
			{
				if(arr1[i]==arr2[j])
				{
					System.out.println("Common element : "+arr2[j]);
				}
			}
		}
	}

}
