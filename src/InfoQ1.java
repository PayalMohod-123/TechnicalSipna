import java.util.*;

public class InfoQ1 
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size of array : ");
		int n = sc.nextInt();
		int A[]=new int[n];
		System.out.println("\nEnter elements of array : ");
		
		for(int i=0;i<n;i++)
		{
			System.out.print("Enter "+(i+1)+" element : ");
			A[i]=sc.nextInt();
		}
		System.out.print("\nEnter total queries : ");
		int q = sc.nextInt();
		int totalSum = 0;
		
		for(int j=1;j<=q;j++)
		{
			System.out.print("\nEnter the type of "+j+"query : ");
			int type = sc.nextInt();
			System.out.print("Enter the starting index : ");
			int L = sc.nextInt();
			System.out.print("Enter the ending index : ");
			int r = sc.nextInt();
			
			if(type==1)//replace the array from L to r
			{
				for(int i=L;i<=r;i++)
				{
					A[i] = ((i-L+1)*A[L]);
				}
			}
			else if(type==2)//sum of the array from L to r
			{
				int sum=0;
				for(int i=L;i<=r;i++)
				{
					sum = sum + A[i];
				}
				totalSum = totalSum+sum;
			}
		}
		
		System.out.print("\nTotal sum of all queries : "+totalSum);
		
	}
}
