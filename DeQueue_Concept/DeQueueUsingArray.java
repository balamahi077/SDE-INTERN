package DeQueue_Concept;

public class DeQueueUsingArray {

    // declare variable -- > blueprint
    int front;
    int rear;
    int size;
    int[] deque;

    // constructor
    public DeQueueUsingArray(int size)
    {
        this.size = size;
        deque = new int[size];
        front = -1;
        rear = -1;
    }

    public void insertFront(int value)
    {
        //step 1 : check overflow
        if((front == 0 && rear == size-1) || (front == rear +1))
        {
            System.out.println("DeQueue Overflow");
            return;
        }

        //step 2 : empty queue
        if(front == -1)
        {
            front = rear = 0;
        }

        //step 3: circular movement
        else if(front == 0)
        {
            front = size -1;
        }

        // step 4: move front backword
        else 
        {
            front--;
        }

        //step 5 : insert element
        deque[front] = value;

    }

    public void insertFromRear(int value)
    {

        //step 1 : overflow check
        if((front == 0 && rear == size -1) || (front == rear +1))
        {
            System.out.println("Overflow");
            return;
        }
        //step 2 : empty queue
        if(front == -1)
        {
            front = rear = 0;
        }

        //step 3: circular movement
        else if(rear == size -1)
        {
            rear = 0;
        }

        //step 4 : move rear forword
        else
        {
            rear++;
        }

        // step 5: insert element
        deque[rear] = value;
    }

    public int deleteFromFront()
    {
        // step 1 : check underFlow
        if(front == -1)
        {
            System.out.println("DeQueue Underflow");
            return -1;
        }

        int value = deque[front];

        // step 2 : single element
        if(front == rear)
        {
            front = rear = -1;
        }

        // step 3 : circular movement
        else if(front == size -1)
        {
            front = 0;
        }
        //step 4 : move front
        else
        {
            front++;
        }

        return value;
    }

    public int deleteFromRear()
    {

        // step 1 : check underFlow
        if(rear == -1)
        {
            System.out.println("DeQueue Underflow");
            return -1;
        }

        int value = deque[rear];

        // step 2 : single element
        if(front == rear)
        {
            front = rear = -1;
        }

        //step 3 : circular movement
        else if(rear == 0)
        {
            rear = size -1;
        }

        // step 4 : move rear
        else
        {
            rear--;
        }

        return value;

    }

    public void display()
    {
        if(front == -1)
        {
            System.out.println("DeQueue is Empty");
            return;
        }

        System.out.println("DeQueue : ");

        int i = front ;
        
        while(true)
        {
            System.out.print(deque[i] + " ");
            if(i == rear)
            {
                break;
            }

            i = (i + 1) % size;
        }

        System.out.println();
    }


    
}
