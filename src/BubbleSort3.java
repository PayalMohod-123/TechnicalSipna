
public class BubbleSort3 
{
	public static void main(String[] args) 
	{
		int arr[] = {1,8,3,6,4,5,9,8,55,24,66,32};
		System.out.println("Initial Array : ");
		printArray(arr);
		int totalSwaps = bubbleSort(arr);
	}
	static int bubbleSort(int arr[])
	{
		int n = arr.length;
		int totalSwaps = 0;
		for(int i=0;i<n-1;i++)
		{
			int swapsInThisPhase = 0;
			for(int j=0;j<n-1-i;j++)
			{
				if(arr[j]>arr[j+1])
				{
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
					swapsInThisPhase++;
					totalSwaps++;
					
					//print swap information
					System.out.print("Swapped indices "+j+" And "+(j+1)+" : ");
					printArray(arr);
				}
			}
			//Early termination check - if no swaps happened in a pass, the array is already sorted.
			System.out.println("Pass "+(i+1)+" Completed with "+swapsInThisPhase+" Swaps.");
			if(swapsInThisPhase == 0)
			{
				break;//already sorted
			}
			System.out.println("Total Swaps : "+totalSwaps);
		}
		return totalSwaps;
	}
	static void printArray(int arr[])
	{
		for(int num : arr)
		{
			System.out.println(num+ " ");
		}
		System.out.println();
	}

}
