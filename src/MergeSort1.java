import java.util.*;
public class MergeSort1
{
	public static void main(String[] args) 
	{
		int arr[] = {500,38,2,27,43,3,37,9,82,1000,10,1};
		System.out.print("Original Array : ");
		System.out.println(Arrays.toString(arr));
		
		mergeSort(arr,0,arr.length-1);
		System.out.print("Sorted Array : ");
		System.out.println(Arrays.toString(arr));
		
	}
	//Function to divide the array
	static void mergeSort(int arr[],int left,int right)
	{
		//Check if array has more than one element
		if(left<right)
		{
			//find middle index
			int mid = (left+right)/2;
			//Sort the left half recursively
			mergeSort(arr,left,mid); //Recursion
			
			//Sort the right half recursively
			mergeSort(arr,mid+1,right); //Recursion
			
			//Merge both sorted half
			merge(arr,left,mid,right);
		}
	}
		//function to merge two sorted array
		static void merge(int arr[],int left,int mid,int right)
		{
			//size of the left array
			int n1 = mid-left+1;
			//size of the right array
			int n2 = right-mid; 
			
			//two temporary arrays
			int L[] = new int[n1];
			int R[] = new int[n2];
			
			//copy the data into the temporary left array
			for(int i=0;i<n1;i++)
			{
				L[i] = arr[left+i];
			}
			//Copy the data in to the new temporary right arrray
			for(int j=0;j<n2;j++)
			{
				R[j] = arr[mid+1+j];
			}
			//initial indices
			int i = 0;
			int j = 0;
			int k = left;
			
			//compare and merge
			while(i<n1&&j<n2)
			{
				if(L[i]<=R[j])
				{
					arr[k] = L[i];
					i++;
				}
				else
				{
					arr[k] = R[j];
					j++;
				}
				k++;
			}
			//	Copy the remaining elements of left array
			while(i<n1)
			{
				arr[k] = L[i];
				i++;
				k++;
			}
//			Copy the remaining elements of right array
			while(j<n2)
			{
				arr[k] = R[j];
				j++;
				k++;
			}
		}
}