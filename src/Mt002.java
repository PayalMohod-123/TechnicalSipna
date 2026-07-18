/*
 * Bus Application 
 * 3 Thread set name 
 * available seats are five 
 * 2 seats for each thread
 * 
 */
class Bus002 extends Thread
{
	int available = 5;
	int seat;
	Bus002(int a)
	{
		seat = a;
	}
	public void run()
	{
		if(available>=seat)
		{
			System.out.println("seats are booked");
			available = available- seat;
		}
		else
		{
			System.out.println("Sorry");
		}
	}
}

public class Mt002 
{
	public static void main(String[] args) 
	{
		Bus002 b1 = new Bus002(2);
		Thread t1 = new Thread();
		Thread t2 = new Thread();
		Thread t3 = new Thread();
		
		t1.start();
		t2.start();
		t3.start();
	}
}





