import java.util.*;

public class Question2 
{
	public static void main(String[] args) 
	{
		int i,n,a;
		String cn;
		Collection c = new ArrayList();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Total Number : ");
		n = sc.nextInt();
		for(i=1;i<=n;i++)
		{
			System.out.print("Enter "+i+" Number : ");
			a = sc.nextInt();
			c.add(a);
			if(a<0)
			{
				c.add(a);
			}
		}
		System.out.println("\nYour Number is : "+c);
	}
}
	

