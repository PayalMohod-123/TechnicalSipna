import java.util.*;

public class Question1 
{
	public static void main(String[] args) 
	{
		int i,n;
		String cn;
		Collection c = new ArrayList();
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Total Cities : ");
		n = sc.nextInt();
		for(i=1;i<=n;i++)
		{
			System.out.print("Enter "+i+" City : ");
			cn = sc.next();
			c.add(cn);
		}
		System.out.println("\nYour Cities : "+c);
	}
}

