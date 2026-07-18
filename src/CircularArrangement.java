import java.util.Scanner;

public class CircularArrangement 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of members: ");
        int n = sc.nextInt();
        if (n < 2) 
        {
            System.out.println("Possible ways = 0");
            return;
        }
        long fact = 1;
        for (int i = 2; i <= n - 2; i++) 
        {
            fact = fact * i;
        }
        long ways = 2 * fact;
        System.out.println("Possible ways = " + ways);
    }
}