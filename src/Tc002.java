
public class Tc002 
{
	public static void main(String[] args) 
	{
		int n = 40;
		boolean arr[] = new boolean[n+1];	
		isPrime(n,arr);
	}
	static void isPrime(int num,boolean arr[])
	{
		for(int i = 2; i*i<=num;i++)
		{
			if(!arr[i])
			{
				for(int j=i*2;j<=num;j=i+j)
				{
					arr[j]=true;
				}
			}
		}
		for(int i=2;i<=num;i++)
		{
			if(!arr[i])
			{
				System.out.println(i);
			}
		}
	}

}
