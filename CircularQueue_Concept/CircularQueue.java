package CircularQueue_Concept;

public class CircularQueue {
    // Circular Queue Using Array
    // Approach :
    // 1. One array location is always left empty -- Sacrifies
    //      Because -> To avoid ambiguity of empty or full
    // 2. front points to the empty location brfore the first element(front = 0)
    // 3. Rear points to last inserted element
    // Empty condition : fornt == rear
    // Full condition : (rear + 1) % size == front
    //      because -> one location is always empty, an array of size N can store only N-1 element
    // Time : Enqueue -- O(1), Dequeue -- O(1)
    // Space : O(n)

    int size;
    int front;
    int rear;
    int[] queue;

    // Constructor -- creates a circular queue
    // initially : front = 0, rear = 0
    // queuis empty beacuse front == rear

    public CircularQueue(int size)
    {
        this.size = size;
        queue = new int[size];
        front = 0;
        rear = 0;
    }
   
    //check if the queue is full
    // Queue becomes full when next position of rear becomes front

    public boolean isFull()
    {
        return (rear + 1) % size == front;
    }

    // check if empty
    // queue is empty when front == rear
    public boolean isEmpty()
    {
        return front == rear;
    }

    // insert element -- enQueue
    // steps :
    // 1. check if queue is full
    // 2. move rear one step
    // 3. insert element
    public void enqueue(int value)
    {
        if(isFull())
        {
            System.out.println("Queue is Full");
            return;
        }

        rear = (rear + 1) % size;
        queue[rear] = value;

    }

    // remove element -- deQueue
    // steps
    // 1. check is Empty
    // 2. move front one step
    // 3.return removed element
    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        front = (front + 1) % size;
        return queue[front];
    }

    // return front element -- Peek()
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }
        return queue[(front + 1) % size];
    }

    // display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return;
        }

        int i = (front + 1) % size;

        do
        {
            System.out.println(queue[i] + " ");
            i = (i + 1) % size;
        } while(i != (rear + 1) % size);
        System.out.println();
    }
    
}
