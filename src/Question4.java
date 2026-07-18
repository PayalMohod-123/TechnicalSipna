//rotate twoD array clockwise
public class Question4 
{
	public static void main(String args[])
	{
		int arr[][] = {{1,2,3},{4,5,6},{7,8,9}};
		
		System.out.println("input");
		print(arr);
		transpose(arr);
		System.out.println("After transpose ");
		print(arr);
		System.out.println("After Reverse ");
		print(arr);
		reverse(arr);
	}
	static void reverse(int[][] arr)
	{
		int n = arr.length;
		for(int i=0;i<n;i++)
		{
			int start = 0;
			int end = n-1;
			
			while(start<end)
			{
				int temp=arr[i][start];
				arr[i][start]=arr[i][end];
				arr[i][end]=temp;
			}
		}
	}
	static void transpose(int[][] arr)
	{
		int n = arr.length;
		for(int i=0;i<n;i++)
		{
			for(int j=i;j<n;j++)
			{
				int temp = arr[i][j];
				arr[i][j]=arr[j][i];
				arr[j][i]=temp;
			}
		}
	}
	
	static void print(int[][] arr)
	{
		for(int[] row : arr)
		{
			for(int val:row)
			{
				System.out.print(val+" ");
			}
			System.out.println();
		}
	}
}
