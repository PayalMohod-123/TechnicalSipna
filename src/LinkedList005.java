class Node1
{
    int transactionId;
    Node1 next;
    Node1(int transactionId)
    {
        this.transactionId = transactionId;
    }
}
public class LinkedList005
{
    public static void main(String args[])
    {
        Node1 head = new Node1(10);
        head.next = new Node1(20);
        head.next.next = new Node1(30);
        head.next.next.next = new Node1(40);
        head.next.next.next.next = new Node1(50);
        head.next.next.next.next.next = head.next;  
        Node1 startNode = findStartingPoint(head);
        if(startNode != null)
            System.out.println("Loop starts at transaction : " + startNode.transactionId);
        else
            System.out.println("No Loop Found");
    }
    static Node1 findStartingPoint(Node1 head)
    {
        Node1 slow = head;
        Node1 fast = head;
        while(fast != null && fast.next != null)
        {
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast)
            {
                Node1 start = head;
                while(start != slow)
                {
                    start = start.next;
                    slow = slow.next;
                }
                return start;
            }
        }
        return null;
    }
}