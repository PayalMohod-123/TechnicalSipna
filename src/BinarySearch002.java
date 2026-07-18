//Binary search using recursion
public class BinarySearch002 
{
	public static void main(String[] args) 
	{
		int arr[] = {10,20,30,40,50,60,70,80,90,100,110,120};
		int target = 70;
		
		int result = payal(arr,0,arr.length-1,target);
		System.out.println("Result : "+result);
	}
	static int payal(int arr[],int left,int right,int target)
	{
		//int mid = (left+right)/2;
		if(left>right)
		{
			return -1;
		}
		int mid = left + (right-left)/2;
		int count = 0;
		if(arr[mid] == target)
		{
			count++;
			System.out.println("Total count : "+count);
			return mid;
		}
		else if(arr[mid]<target)
		{
			return payal(arr,mid+1,right,target);
		}
		else
		{
			return payal(arr,left,mid-1,target);
		}
	}
}

