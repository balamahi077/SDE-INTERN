package DeQueue_Concept;

import java.util.ArrayDeque;
import java.util.Deque;

public class QueueUsingStack {
    
    Deque<Integer> addStack = new ArrayDeque<>();
    Deque<Integer> removeStack = new ArrayDeque<>();

    public QueueUsingStack()
    {

    }

    public void enQueue(int value)
    {
        
        addStack.push(value);
        System.out.println( value + " Inserted");
    }

    public int deQueue()
    {
        if(isEmpty())
        {
            System.err.print("Stack is Empty ");
            return -1;
        }
        if(removeStack.isEmpty())
        {
            while(!addStack.isEmpty())
                removeStack.push(addStack.pop());
        }

        return removeStack.pop();
    }

    public int peek()
    {
        if(isEmpty())
        {
            System.err.print("Stack is Empty ");
            return -1;
        }
        if(removeStack.isEmpty())
        {
            while(!addStack.isEmpty())
            {
                removeStack.push(addStack.pop());
            }
        }
        return removeStack.peek();
    }
    

    public boolean isEmpty()
    {
        if(addStack.isEmpty() && removeStack.isEmpty())
        {
            return true;
        }
        return false;
    }
}
