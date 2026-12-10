package Collections_Concept.Generics;

public class StackGenerics<T> {
    
    private int top = -1;
    private int size = 0;
    private Object values[];

    public StackGenerics(int sizeOfStack)
    {
        this.values = new Object[sizeOfStack];
        this.size = sizeOfStack;
    }

    // push() method
    public void push(T value)
    {
        if(this.top == this.size-1)
        {
            // System.out.println("Stack is Full");
        }
        this.top++;
        this.values[this.top] = value;
    }

    //peek() method
    public int peek()
    {
        if(this.top == -1)
        {
            // System.out.println("Stack is Empty Index idiot");
            return -1;
        }
        return (int) this.values[this.top];
    }

    //pop() method
    public T pop()
    {
        if(this.top == -1)
        {
            System.out.println("Stack is Empty idiot");
            return -1;
        }
        int index = this.top;
        this.top--;
        return (T) this.values[index];
    }

    //isEmpty
    boolean isEmpty()
    {
        return top == -1;
    }

    // isFull
    boolean isFull()
    {
        return top == size -1;
    }

    //display
    void display()
    {
        for(int i = top; i > -1; i--)
        {
            System.out.println(values[i]);
        }
    }
}
