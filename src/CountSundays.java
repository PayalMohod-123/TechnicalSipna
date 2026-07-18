import java.util.Scanner;

public class CountSundays 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int n = sc.nextInt();

        int sundays;

        if (n % 7 == 0)
        {
            sundays = n / 7;
        } 
        else 
        {
            sundays = (n / 7) + 1;
        }

        System.out.println("Maximum Sundays = " + sundays);
    }
}