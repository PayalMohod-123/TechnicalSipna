/*
 *  next greater element
 *  Q2 - Given an array for every element find the next greater element from the right if no greater element exists ,print -1
 */
import java.util.*;
public class Stack3 
{
	public static void main(String[] args) 
	{
		int arr[] = {12,10,13,7,9};
		int n = arr.length;
		
		Stack<Integer> s = new Stack<>();
		int result[] = new int[n];
		
		for(int i=n-1;i>=0;i--)
		{
			while(!s.isEmpty() && s.peek()<=arr[i])
			{
				s.pop();
			}
			if(s.isEmpty())
			{
				result[i] = -1;
			}
			else
			{
				result[i] = s.peek();
			}
			s.push(arr[i]);
		}
		for(int i=0;i<n;i++)
		{
			System.out.println(arr[i]+"------>"+result[i]);
		}
		
	}
}
