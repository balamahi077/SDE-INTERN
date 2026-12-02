package Queue_Concept;

public class QueueUsingArray {
    
    public static void main(String[] args) {

        Queue queue = new Queue(6);

        System.out.println("-------------------");
        System.out.println("Inilially");
        System.out.println("-------------------");
        
        queue.display();
        System.out.println();

        System.out.println("Is Queue is Empty : "+ queue.isEmpty());

        System.out.println("-------------------");
        System.out.println("Enqueue Operations");
        System.out.println("-------------------");

        queue.enqueue(5);
        queue.enqueue(10);
        queue.enqueue(15);
        queue.enqueue(20);
        queue.enqueue(25);
        queue.enqueue(30);

        System.out.println();

        System.out.println("After inserting Elements");
        queue.display();
        System.out.println();
        System.out.println();

        System.out.println("Is Queue is Full : " + queue.isFull());
        System.out.println();

        System.out.println("First Element : " + queue.first());
        System.out.println();

        System.out.println("Last Element : "+ queue.last());
        System.out.println();

        System.out.println("-------------------");
        System.out.println("Dequeue Operations");
        System.out.println("-------------------");

        System.out.println(queue.dequeue() + " deleted");

        System.out.println("First Element "+ queue.first());

        System.out.println(queue.dequeue() + " deleted");

        System.out.println("First Element " + queue.first());

        System.out.println("-------------------");
        System.out.println("Dequeue remaining Elements");
        System.out.println("-------------------");
        System.out.println(queue.dequeue() + " deleted");
        System.out.println(queue.dequeue() + " deleted");
        System.out.println(queue.dequeue() + " deleted");
        System.out.println(queue.dequeue() + " deleted");

        System.out.println();

        System.out.println("Is Queue is Full : " + queue.isFull());

        System.out.println("Is Queue is Empty : "+ queue.isEmpty());

        System.out.println("-------------------");
        System.out.println("Checking Edge cases");
        System.out.println("-------------------");

        System.out.println("Removing one more Element");
        queue.dequeue();
        
        
    }
}
