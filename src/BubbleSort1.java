//Bubble sort is a simple sorting algorithm that repeatedly steps through the list, compares adjucent elements , 
//and swaps them if they are in the wrong order . The process is repeated until the array is sorted
public class BubbleSort1 
{
	public static void main(String[] args) 
	{
		int data[] = {100,5,2,8,6,34,3,4,2,9,300};
		System.out.println("Before Sorting : ");
		for(int num : data)
		{
			System.out.print(num+ " ");
		}
		bubbleSort(data);
		System.out.println();
		System.out.println("\nAfter Sorting : ");
		for(int num : data)
		{
			System.out.print(num+ " ");
		}
	}
	static void bubbleSort(int data[])
	{
		int count = 0;
		int n = data.length;
		for(int i=0;i<n-2;i++)
		{
			for(int j=0;j<=n-2;j++)
			{
				if(data[j]>data[j+1])
	             {
	                int temp = data[j];
	                data[j] = data[j+1];
	                data[j+1] = temp;
	                count++;
	             }
			}
		}
		System.out.println();
		System.out.println(count);
	}
}
