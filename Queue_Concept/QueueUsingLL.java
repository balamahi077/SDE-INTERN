package Queue_Concept;

public class QueueUsingLL {

//Queue using linked list
// Insertion : Rear
// Deletion : Front
// FIFO(first in first out)
// TC :
// Enqueue : O(1)
// Dequeue : O(1)
// Peek : O(1)
// Display : O(n)
// IsEmpty : O(1)
// Space Complixity : one nodes uses O(1) space therefor total space is O(n)


        //Inilially queue has no nodes
    QueueLLNode front;
    QueueLLNode rear;

    QueueUsingLL()
    {
        front = null;
        rear = null;
    }

    public boolean isEmpty()
    {
        return front == rear;
    }

    public void enqueue(int value)
    {
        QueueLLNode newNode = new QueueLLNode(value);

        if(isEmpty())
        {
            front = newNode;
            rear = newNode;

        }
        else
        {
            rear.next = newNode;
            rear = newNode;
        }

        System.out.println(value + " Inserted");
    }

    public int dequeue()
    {
        // check queue is empty
        if(isEmpty())
        {
            return -1;
        }

        // store deleted value
        int value = front.data;

        // move front
        front = front.next;

        // if queue is empty rear also should become empty
        if(front == null)
        {
            rear = null;
        }

        // return deleted value
        return value;


    }

    // peek() --> front
    public int peek()
    {
        if(isEmpty())
        {
            return -1;
        }
        return front.data;
    }

    public void display()
    {
        if(isEmpty())
        {
            return ;
        }

        QueueLLNode temp = front;

        while(temp != null)
        {
            System.out.print(temp.data + " ");

            if(temp.next != null)
            {
                System.out.print("-->");
            }
            temp = temp.next;
        }
        System.out.print("<-- Rear");
    }
}
