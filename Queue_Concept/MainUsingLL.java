package Queue_Concept;

public class MainUsingLL {
    
    public static void main(String[] args) {
        
        QueueUsingLL queue = new QueueUsingLL();

        System.out.println("----------------");
        System.out.println("Initially");
        System.out.println("----------------");

        queue.display();

        System.out.println();
        System.out.println("Is Queue is Empty : " + queue.isEmpty());

        System.out.println("----------------");
        System.out.println("Enqueue");
        System.out.println("----------------");

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);

        queue.display();

        System.out.println("Front element : " + queue.peek());

        System.out.println();

        System.out.println("----------------");
        System.out.println("Dequeue");
        System.out.println("----------------");

        System.out.println("Remove One element  : " + queue.dequeue());

        System.out.println();
        
        queue.display();

        System.out.println();

        System.out.println("Remove all elements");
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());

        System.out.println();

        System.out.println("Is queue is empty : " + queue.isEmpty());

        System.out.println();

        System.out.println("Try one more dequeue ");

        System.out.println(queue.dequeue());

        System.out.println();

        System.out.println("try one peek");

        System.out.println(queue.peek());






    }
}
