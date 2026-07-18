
public class SelectionSort1 
{
	public static void main(String[] args)
	{
		int arr[] = {20,10,30,11,60,9,2};
		for(int i = 0; i<arr.length-1;i++)
		{
			int min = i;
			for(int j = i+1;j<arr.length;j++)
			{
				if(arr[j]<arr[min])
				{
					min = j;
				}
			}
			int temp = arr[min];
			arr[min] = arr[i];
			arr[i] = temp;
		}
		System.out.println(java.util.Arrays.toString(arr));
	}
}
