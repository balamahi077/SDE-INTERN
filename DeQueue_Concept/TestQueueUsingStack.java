package DeQueue_Concept;

public class TestQueueUsingStack {
    
    public static void main(String[] args) {
        
        QueueUsingStack queue = new QueueUsingStack();

        queue.enQueue(10);
        queue.enQueue(20);
        queue.enQueue(30);

        System.err.println("Peek --> " + queue.peek());
        
        System.err.println("Dequeue --> " + queue.deQueue());
        
        queue.enQueue(40);
        
        queue.enQueue(50);
        
        System.err.println("Dequeue --> " +queue.deQueue());
        
        System.err.println("Dequeue --> " +queue.deQueue());
        
        System.err.println("Peek --> " +queue.peek());
        
        System.err.println("Dequeue --> " +queue.deQueue());
        
        System.err.println("Dequeue --> " +queue.deQueue());
        
        System.err.println("Dequeue --> " +queue.deQueue());


    }
}
