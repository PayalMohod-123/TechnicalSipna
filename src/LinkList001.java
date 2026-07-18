import java.util.*;
import java.util.LinkedList;
public class LinkList001 
{
	public static void main(String[] args) 
	{
		LinkedList<String> list = new LinkedList();
		list.add("Apple");
		list.add("Mango");
		list.add("Banana");
		list.add("Cherry");
		System.out.println(list);
		list.addFirst("Orange");
		System.out.println(list);
		for(String f : list)
		{
			System.out.println(f);
		}
	}
}
