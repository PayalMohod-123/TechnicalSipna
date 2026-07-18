class Booking
{
	int available = 10;
	void print(int seat)
	{
		System.out.println("Hello : "+Thread.currentThread().getName());
		System.out.println("Hello : "+Thread.currentThread().getName());
		System.out.println("Hello : "+Thread.currentThread().getName());
		
		synchronized (this) {
			String name = Thread.currentThread().getName();
			if(available>=seat)
			{
				System.out.println(name+" : Seates are booked----");
				available = available-seat;
				System.out.println("available seats : "+available+" only-----");
			}
			else {
				System.out.println(name+" : Sorry----");
				System.out.println("available seats : "+available+" only-----");			
			}
		}
		System.out.println("Bye : "+Thread.currentThread().getName());
		System.out.println("Bye : "+Thread.currentThread().getName());
		System.out.println("Bye : "+Thread.currentThread().getName());
	}
	
}
class Blocklevel003 extends Thread
{
	static Booking b;
	int seat;
	public void run()
	{
		b.print(seat);
	}
	public static void main(String args[])
	{
		b = new Booking();
		
		Blocklevel003 t1 = new Blocklevel003();
		Blocklevel003 t2 = new Blocklevel003();
		
		t1.setName("Vaishnavi");
		t2.setName("Payal");
		
		t1.seat = 6;
		t2.seat = 7;
		
		t1.start();
		t2.start();
		
	}
}