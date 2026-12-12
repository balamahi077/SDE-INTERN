package DeQueue_Concept;

import java.util.ArrayDeque;
import java.util.Deque;

public class DemoDequeue {
    
    public static void main(String[] args) {

        DequeueDemo();
        
    }

    public static void DequeueDemo()
    {

        Deque<Integer> myDeque = new ArrayDeque<Integer>();

        // Inserting
        myDeque.push(1);
        System.err.println(myDeque);

        myDeque.offer(2);
        System.err.println(myDeque);

        myDeque.offerFirst(3);
        System.err.println(myDeque);

        myDeque.offerLast(4);
        System.err.println(myDeque);

        myDeque.add(6);
        System.err.println(myDeque);

        myDeque.removeFirst();
        System.err.println(myDeque);

        myDeque.removeLast();
        System.err.println(myDeque);

        myDeque.pop();
        System.err.println(myDeque);

        
        System.err.println(myDeque.peek());

        myDeque.poll();
        System.err.println(myDeque);



        
    }
}
