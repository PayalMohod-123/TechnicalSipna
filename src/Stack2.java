/*
 * Q1 - sort a stack using another stack (temporary stack) and another temporary variable
 * sort the element of the stack in ascending order using only stack operations
 * don't use array,list,etc
 * Input - 34,3,31,98,92,23
 */

import java.util.Stack;

public class Stack2 
{
	public static void main(String[] args) 
	{
		Stack<Integer> s1 = new Stack<>();
		System.out.println("Is stack empty "+s1.isEmpty());
		s1.push(34);
		s1.push(3);
		s1.push(500);
		s1.push(31);
		s1.push(98);
		s1.push(92);
		s1.push(2);
		s1.push(23);
		
		System.out.println("Before sorting : "+s1);
		sort(s1);
		System.out.println("After sorting : "+s1);
	}
	static void sort(Stack<Integer> s1)
	{
		Stack<Integer> tempStack = new Stack<>();
		
		//While loop run until the original stack become empty
		while(!s1.isEmpty())
		{
			//Pop the top from original stack and store it in the variable temp
			int temp = s1.pop();
			
			while(!tempStack.isEmpty() && tempStack.peek()>temp)
			{
				s1.push(tempStack.pop());
			}
			tempStack.push(temp);
		}
		while(!tempStack.isEmpty())
		{
			s1.push(tempStack.pop());
		}
	}

}






