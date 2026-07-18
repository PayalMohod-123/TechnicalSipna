import java.util.*;
import java.text.*;

class Account
{
	Scanner sc = new Scanner(System.in);
	DecimalFormat df1 = new DecimalFormat("###,##0.00' Rupee'");
	DecimalFormat df2 = new DecimalFormat("###,##0.00' Doller'");
	
    private int CN;
    private int pn;
    
    double CB = 2000;
    double SB = 1000;

    void setCustomerNumber(int cn)//setters
    {
        CN = cn;
    }

    void setPINNumber(int pn)//setters
    {
        this.pn  = pn;
    }
    int getCustomerNumber()//getters
    {
        return CN;
    }
    int getPINNumber()//getters
    {
        return pn;
    }
    
    void getCurrentBalance()
    {
    	System.out.println("\n------------------");
    	System.out.println("Current Account Balance : "+df1.format(CB)+"\n");
    }
    
    void getSavingBalance()
    {
    	System.out.println("\n------------------");
    	System.out.println("Saving Account Balance : "+df2.format(SB)+"\n");
    }
    
    void getCurrentWithdrawInput()
    {
    	System.out.println("\n--------------------");
    	System.out.println("Current Account Balance : "+df1.format(CB)+"\n");
    	System.out.println("Enter Withdraw Amount : ");
    double amt =	sc.nextDouble();
    
    if(CB>=amt)
    {
    	System.out.println("\nTransaction Successfull. ");
    	calcCurrentWithdraw(amt);
    	System.out.println("New Current Account Balance : "+df1.format(CB)+"\n");
    }
    else
    {
    	System.out.println("\nInsufficient Balance ");
    }
    }
    
    double calcCurrentWithdraw(double amt)
    {
	    	CB = CB-amt;
	    	return CB;
    }
    
    void getSavingWithdrawInput()
    {
    	System.out.println("\n--------------------");
    	System.out.println("Current Account Balance : "+df1.format(CB)+"\n");
    	System.out.println("Enter Withdraw Amount : ");
    double amt =	sc.nextDouble();
    
    if(SB>=amt)
    {
    	System.out.println("\nTransaction Successfull. ");
    	calcSavingWithdraw(amt);
    	System.out.println("New Current Account Balance : "+df2.format(SB)+"\n");
    }
    else
    {
    	System.out.println("\nInsufficient Balance ");
    }
    }
    double calcSavingWithdraw(double amt)
    {
	    	SB = SB-amt;
	    	return SB;
    }
    
}

class OptionMenu extends Account
{
    Scanner sc = new Scanner(System.in);
    HashMap<Integer, Integer> bankData = new HashMap();

    void getLogin()
    {
       do
       {
        try
       {
        bankData.put(11111,111);
        bankData.put(11112,222);
        bankData.put(11113,333);
        bankData.put(11114,444);
        bankData.put(11115,111);

        System.out.println("Welcome to the SIPNA ATM\n");

        System.out.print("Enter Customer Number: ");
        setCustomerNumber(sc.nextInt());

        System.out.print("Enter PIN Number: ");
        setPINNumber(sc.nextInt());

        int P = getCustomerNumber();
        int Q = getPINNumber();
        
        if(bankData.containsKey(P) && bankData.get(P)==Q) 
        {
            getAccountType();
        }
        else
        {
            System.err.println("\nWrong Customer Number OR PIN Number.");
            System.out.println("Enter valid customer number and PIN number.");
        }

       } 
       catch(Exception e)
       {
            System.err.println("\nEnter Only Numbers.");
            System.out.println("Characters & Symbols are not allowed.");
            sc.next();
            getLogin();
       }
       }while(true);
    }

    void getAccountType()
    {
        System.out.println("--------------------------------");
        System.out.println("\n\nEnter Type of Account");
        System.out.println("\nChoice 1 : Current Account");
        System.out.println("\nChoice 2 : Saving Account");
        System.out.println("\nChoice 3 : Exit");
        System.out.print("\nChoice : ");
        int ch = sc.nextInt();

        switch(ch)
        {
            case 1:getCurrent();
                break;
            case 2:getSaving();
                break;
            case 3:
                System.out.println("Thank you for Visiting.");
                System.out.println("Visit Again");
                break;
            default:
                System.err.println("\nInavalid choice.");
                System.out.println("Enter Valid Choice\n");
                getAccountType();
                break;
        }
    }
    
    void getCurrent()
    {
    	System.out.println("\n----------------------");
    	System.out.println("Current Account");
    	System.out.println("\n---------------");
    	System.out.println("\nChoice 1: View Balance.");
    	System.out.println("Choice 2: Withdraw Funds.");
    	System.out.println("Choice 3: Deposite Funds.");
    	System.out.println("Choice 4: Exit.");
    	System.out.println("\nChoice : ");
    	
    	int ch = sc.nextInt();
    	
    	switch(ch)
        {
            case 1:getCurrentBalance();
            getAccountType();
                break;
            case 2:getCurrentWithdrawInput();
            getAccountType();
                break;
            case 3:
                break;
            case 4:
            	System.out.println("Thank you for Visiting.");
                System.out.println("Visit Again");
            	break;
            default:
                System.err.println("\nInavalid choice.");
                System.out.println("Enter Valid Choice\n");
                getCurrent();//recursion
                break;
        }
    }
    
    void getSaving()
    {
    	System.out.println("\n----------------------");
    	System.out.println("Svaing Account");
    	System.out.println("\n---------------");
    	System.out.println("\nChoice 1: View Balance.");
    	System.out.println("Choice 2: Withdraw Funds.");
    	System.out.println("Choice 3: Deposite Funds.");
    	System.out.println("Choice 4: Exit.");
    	System.out.println("\nChoice : ");
    	
    	int ch = sc.nextInt();
    	
    	switch(ch)
        {
            case 1:getSavingBalance();
            getAccountType();
                break;
            case 2:getSavingWithdrawInput();
            getAccountType();
                break;
            case 3:
                break;
            case 4:
            	System.out.println("Thank you for Visiting.");
                System.out.println("Visit Again");
            	break;
            default:
                System.err.println("\nInavalid choice.");
                System.out.println("Enter Valid Choice\n");
                getSaving();//recursion
                break;
        }
    }
}

public class ATM
{
    public static void main(String[] args) {
        
        OptionMenu op = new OptionMenu();
        op.getLogin();
        //op.getAccountType();
    }
}