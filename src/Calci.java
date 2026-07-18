class Print
{
	void printTable(int n)
	{
		for(int i=1;i<=10;i++)
		{
			System.out.println(i*n);
		}
	}
}
class Five extends Thread
{
	Print F;
	Five(Print f)
	{
		F=f;
	}
	public void run()
	{
		F.printTable(5);
	}
}

class Seven extends Thread
{
	Print S;
	Seven(Print s)
	{
		S=s;
	}
	public void run()
	{
		S.printTable(7);
	}
}

public class Calci 
{
	public static void main(String[] args) 
	{
		Print op = new Print();
		
		Five t1 = new Five(op);
		Seven t2 = new Seven(op);
		
		t1.start();
		t2.start();
	}
}
