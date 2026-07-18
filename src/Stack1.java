import java.util.*;
public class Stack1 
{
	public static void main(String[] args) 
	{
		Stack<Integer> s1 = new Stack<>();
		System.out.println("Is stack empty "+s1.isEmpty());
		s1.push(10);
		s1.push(20);
		s1.push(30);
		s1.push(40);
		
		System.out.println("Our stack data : "+s1);
		System.out.println("Top Element : "+s1.peek());
		
		System.out.println("Deleted elements : "+s1.pop());
		System.out.println("Our stack data : "+s1);
		System.out.println("Top Element : "+s1.peek());
	}
}
