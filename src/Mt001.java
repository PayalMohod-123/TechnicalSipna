/*
 * Multi threading
 * step1: import java.lang package
 * step2: A) by extending thread class 
 *   	  B) by incrementing runnable interface (best approach)
 * step3: Initialize the run() method 
 * step4: give the public to the run method
 * step5: Implementation
 * step6: Create the number of threads
 * step7: Start the threads
 * 
 * Thread life cycle : 
 * 5 phases:
 * 1) new state(Born)
 * 2)runnable state(ready)
 * 3)running state(Execution)
 * 4)waiting state(block)
 * 5)exit state (terminate)
 */





class Demo003 extends Thread 
{
	public void run()
	{
		for(int i=1;i<=3;i++)
		{
			System.out.println("Bye Sipna ");
			try 
			{
				Thread.sleep(2000);
			} 
			catch (InterruptedException e) 
			{
				e.printStackTrace();
			}
		}
	}
}
public class Mt001 
{
	public static void main(String[] args) 
	{
		Demo003 d3 = new Demo003();
		d3.start();
		for(int i=1;i<=3;i++)
		{
			System.out.println("Hello Sipna ");
			try 
			{
				Thread.sleep(2000);
			} 
			catch (InterruptedException e) 
			{
				e.printStackTrace();
			}
		}
	}
}
