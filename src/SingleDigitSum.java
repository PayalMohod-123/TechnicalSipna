import java.util.Scanner;
public class SingleDigitSum 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        System.out.print("Enter R: ");
        int r = sc.nextInt();
        for (int i = 1; i <= r; i++) 
        {
            int sum = 0;
            while (n > 0) {
                sum = sum + (n % 10);
                n = n / 10;
            }
            n = sum;
            if (n < 10)
                break;
        }
        System.out.println("Result = " + n);
    }
}