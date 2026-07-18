class Engine
{
	void start()
	{
		System.out.println("Engine is Starting");
	}
}

class Car
{
	Engine eng;
	Car()
	{
		eng = new Engine();
	}
	void drive()
	{
		eng.start();
		System.out.println("Car is Driving");
	}
}
public class Heirarchy 
{
	public static void main(String[] args) 
	{
		Car c = new Car();
		c.drive();
	}

}
