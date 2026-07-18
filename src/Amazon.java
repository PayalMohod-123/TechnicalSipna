/*
 * Amazon - Customer priority ranking 
 * Problem - An e-commerce platform stores customer orders. Each order has - OrderId 
 */

import java.util.Scanner;
class Customer
{
    String customerId;
    String customerName;
    int priorityScore;
}
public class Amazon
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("-------------------------------------------------");
        System.out.println("*        AMAZON FESTIVAL OFFER SYSTEM          *");
        System.out.println("-------------------------------------------------");

        System.out.print("Enter Number of Customers : ");
        int n = sc.nextInt();
        sc.nextLine();

        Customer customer[] = new Customer[n];

        System.out.println("\n--------- Enter Customer Details ---------");

        for(int i = 0; i < n; i++)
        {
            customer[i] = new Customer();

            System.out.println("\nCustomer " + (i + 1));

            System.out.print("Enter Customer ID : ");
            customer[i].customerId = sc.nextLine();

            System.out.print("Enter Customer Name : ");
            customer[i].customerName = sc.nextLine();

            System.out.print("Enter Priority Score : ");
            customer[i].priorityScore = sc.nextInt();
            sc.nextLine();
        }

        // Before Sorting
        System.out.println("\n----------------------------------------------");
        System.out.println("         CUSTOMERS BEFORE SORTING");
        System.out.println("------------------------------------------------");

        System.out.println("CustomerID\tName\t\tPriority");

        for(int i = 0; i < n; i++)
        {
            System.out.println(customer[i].customerId + "\t\t"
                    + customer[i].customerName + "\t\t"
                    + customer[i].priorityScore);
        }
        for(int i = 0; i < n - 1; i++)
        {
            for(int j = 0; j < n - i - 1; j++)
            {
                if(customer[j].priorityScore < customer[j + 1].priorityScore)
                {
                    Customer temp = customer[j];
                    customer[j] = customer[j + 1];
                    customer[j + 1] = temp;
                }
            }
        }
        System.out.println("\n----------------------------------------------");
        System.out.println("      AMAZON FESTIVAL PRIORITY LIST");
        System.out.println("------------------------------------------------");

        System.out.println("Rank\tCustomerID\tName\t\tPriority");

        for(int i = 0; i < n; i++)
        {
            System.out.println((i + 1) + "\t"
                    + customer[i].customerId + "\t\t"
                    + customer[i].customerName + "\t\t"
                    + customer[i].priorityScore);
        }
        System.out.println("\n----------------------------------------------");
        System.out.println(" Congratulations!");
        System.out.println("Priority ranking completed successfully.");
        System.out.println(" Festival offers will be assigned");
        System.out.println("Happy Shopping!");
        System.out.println("------------------------------------------------");
    }
}