import java.util.*;
import java.util.LinkedList;
public class LinkedList002 
{
	public static void main(String[] args) 
	{
//		//Q1 - Reverse a LinkedList
//		LinkedList<Integer> list  = new LinkedList(Arrays.asList(1,2,3,4,5));
//		System.out.println("Input  : "+list);
//		Collections.reverse(list);
//		System.out.println("Output : "+list);
		
		//Q2 - Find the middle element of the LinkedList.
//		LinkedList<Integer> list  = new LinkedList(Arrays.asList(10,20,30,40,50));
//		int middle = list.size()/2;
//		System.out.println("Middle element : "+list.get(middle));
		
		//Remove Duplicate from LinkedList
		LinkedList<Integer> list  = new LinkedList(Arrays.asList(10,30,30,50,60,50,90,90,40,50,20,20));
		System.out.println("Input : "+list);
		Set<Integer> set = new LinkedHashSet(list);
		list.clear();
		list.addAll(set);
		System.out.println("Output : "+list);
	}

}
