class Bank002 extends Thread
{
	static int availableBalance = 5000;
	static int amount;
	Bank002(int a)
	{
		amount = a;
	}
	public void run() 
	{
		payal();
	}
	public synchronized void payal()
	{
		String name = Thread.currentThread().getName();
		
			if(availableBalance>=amount)
			{
				System.out.println(name + " Withdraw amount ");
				availableBalance = availableBalance- amount;
			}
			else
			{
				System.out.println(name+ " Sorry");
			}
	}
}
public class Bank001 
{

	public static void main(String[] args) 
	{
		Bank002 b1 = new Bank002(2000);
		
		Thread t1 = new Thread(b1);
		Thread t2 = new Thread(b1);
		
		Bank002 b2 = new Bank002(2000);
		
		Thread t3 = new Thread(b2);
		Thread t4 = new Thread(b2);
		
		t1.setName("Payal");
		t2.setName("VN");
		t3.setName("BP");
		t4.setName("RG");

		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
	}

}
