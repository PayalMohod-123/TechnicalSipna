import java.util.*;
class Channel
{
	List<CustomerSubscriber> subs = new ArrayList();
	String Title;
	void subscribe(CustomerSubscriber sub)
	{
		subs.add(sub);
	}
	void unsubscribe(CustomerSubscriber sub)
	{
		subs.remove(sub);
	}
	void upload(String Title)
	{
		this.Title = Title;
		notifySubscribers();
	}
	void notifySubscribers()
	{
		for(CustomerSubscriber sub : subs)
		{
			sub.update();
		}
	}
}
class CustomerSubscriber
{
	String name;
	Channel worldAffairs = new Channel();
	CustomerSubscriber(String name)
	{
		this.name = name;
	}
	void subscribeChannel(Channel ch)
	{
		worldAffairs = ch;
	}
	void update()
	{
		System.out.println("Hello : "+name+", Video uploaded : "+worldAffairs.Title);
	}
}
public class Yt001 
{
	public static void main(String[] args) 
	{
		Channel c = new Channel();
		
		CustomerSubscriber cs1 = new CustomerSubscriber("Payal");
		CustomerSubscriber cs2 = new CustomerSubscriber("Vaishnavi");
		CustomerSubscriber cs3 = new CustomerSubscriber("Bhumi");
		CustomerSubscriber cs4 = new CustomerSubscriber("Riddhi");
		CustomerSubscriber cs5 = new CustomerSubscriber("Daa");
		
		c.subscribe(cs1);
		c.subscribe(cs2);
		c.subscribe(cs3);
		c.subscribe(cs5);
		
		c.unsubscribe(cs5);
		
		cs1.subscribeChannel(c);
		cs2.subscribeChannel(c);
		cs3.subscribeChannel(c);
		cs5.subscribeChannel(c);
		
		c.upload("America - Iran War");
	}
}
