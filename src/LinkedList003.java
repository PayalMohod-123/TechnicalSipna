//creating a custom LinkedList(Manually)

//Represent one element of the LinkedList.
class Node
{
	int transactionId;//Store the value of the Node.
	Node1 next;//Stores the reference to the next node in the list.
		      // Initially its null.
	Node(int transactionId)//Constructor to initialize a new Node
	{
		this.transactionId = transactionId;//Sets the Node's data.
		this.next = null;// Ensures it doesn't point to any other node initially. 
	}
}
class LinkedList
{
	// Declares a class with head node that marks the start of the list.
	Node1 head;
	void add(int transactionId)
	{
		Node1 newNode = new Node1(transactionId);
		//if the list is empty(head==null).
		//set the new node as the head of the list.
		if(head == null)
		{
			head = newNode;
		}
		//if list is not empty start from the head node 
		else
		{
			Node1 current = head;
			while(current.next != null)
			{
				current = current.next;
			}
			current.next = newNode;
		}
	}
	void printList()
	{
		Node1 current = head;
		while(current != null)
		{
			System.out.println(current.transactionId);
			current = current.next;
		}
	}
}
public class LinkedList003 
{
	public static void main(String[] args) 
	{
		LinkedList list = new LinkedList();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		list.printList();
	}

}
