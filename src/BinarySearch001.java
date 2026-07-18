//Binary search using iteration 
public class BinarySearch001 
{
	public static void main(String[] args) 
	{
		int arr[] = {10,20,30,40,50,60};
		int target = 50;
		int left = 0;
		int right = arr.length -1;
		int count = 0;
		while(left<=right)
		{
			int mid = (left+right)/2;
			count++;
			if(arr[mid] == target)
			{
				System.out.println("Element found at index : "+mid);
				System.out.println("Total Comparisons : "+count);
				return;
			}
			else if(arr[mid]<target)
			{
				left = mid+1;
			}
			else
			{
				right = mid-1;
			}
		}
		System.out.println("Element not found.");
	}

}
