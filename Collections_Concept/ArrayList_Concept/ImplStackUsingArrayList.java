package Collections_Concept.ArrayList_Concept;

import java.util.ArrayList;

public class ImplStackUsingArrayList {
    
    private int size = 0;
    ArrayList<Integer> stack = new ArrayList<>();

    public ImplStackUsingArrayList( int size)
    {
        this.size = size;
    }

    public void push(int value)
    {
        if(stack.size() == this.size)
        {
            System.out.println("Stack is Full");
            return;
        }
        
        stack.addLast(value);

    }

    public int pop()
    {
        if(stack.size() > 0)
        {
            return stack.removeLast();
        }
        else
        {
            System.err.print("Stack is Empty ");
            return -100;
        }

    }

    public int peek()
    {
        if(stack.size() > 0)
        {
            return stack.getLast();
        }
        else
        {
            System.err.print("Stack is Empty ");
            return -100;
        }
    }

    public boolean isEmpty()
    {

        if(stack.size() == 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public void display()
    {
        for (Integer value : stack) {
            
            System.err.print(value + " ");
        }
    }

    
}
