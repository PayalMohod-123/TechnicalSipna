//Use Floyed's algorithm to detect the Cycle
//Cycle detection and removal.
class Node2
{
	int data;
	Node2 next;
	Node2(int data)
	{
		this.data = data;
	}
}
public class LinkedList004
{
	public static void main(String args[])
	{
		Node2 head = new Node2(10);
		head.next = new Node2(20);
		head.next.next = new Node2(30);
		head.next.next.next = new Node2(40);
		head.next.next.next.next = new Node2(50);
		//Loop
		head.next.next.next.next.next = head.next;
		boolean hasCycle = detectCycle(head);
		System.out.println("Is cycle detected? : "+hasCycle);
		printList(head);
	}
	static boolean detectCycle(Node2 head)
	{
		Node2 slow = head;
		Node2 fast = head;
		
		while(fast!=null && fast.next != null)//null nhi mila
		{
			slow = slow.next;
			fast = fast.next.next;
			if(slow == fast)
			{
				removeCycle(head,slow);
				return true;
			}
		}
		return false;
	}
	static void removeCycle(Node2 head, Node2 meetingPoint)
	{
		Node2 start = head;
		
		while(start.next != meetingPoint.next)
		{
			start = start.next;
			meetingPoint = meetingPoint;
		}
		meetingPoint.next=null;
	}
	static void printList(Node2 head)
	{
		Node2 current = head;
		while(current != null)
		{
			System.out.println(current.data);
			current = current.next;
		}
	}
}

