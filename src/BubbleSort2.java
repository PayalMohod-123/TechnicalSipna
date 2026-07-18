/*
 * Q - Implement bubble sort such that after every swap , the algorithm prints the current state of the array along 
 * with indices that were swap.
 * Additionally , at the end , print the total number of swaps and how many swaps occured in each pass.
 */
public class BubbleSort2 
{
	public static void main(String[] args) 
	{
		int arr[] = {100,6,7,1,3,4,9,10,15,8,95};
		int n = arr.length;
		System.out.println("Before Sorting : ");
		for(int num : arr)
		{
			System.out.print(num+ " ");
		}
		bubbleSort(arr);
	}
	static void bubbleSort(int arr[])
	{
		int temp = 0;
		int count = 0;
		int n = arr.length;
		for(int i=0;i<n-2;i++)
		{
			for(int j=0;j<=n-2;j++)
			{
				if(arr[j]>arr[j+1])
	             {
	                temp = arr[j];
	                arr[j] = arr[j+1];
	                arr[j+1] = temp;
	                count++;
	             }
				System.out.println("Count : "+count+" Swaps : "+(j+1));
			}
		}
		System.out.println();
		System.out.println(count);
	}

}
