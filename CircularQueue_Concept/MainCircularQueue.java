package CircularQueue_Concept;

public class MainCircularQueue {
    
    public static void main(String[] args) {
        
        CircularQueue cQ = new CircularQueue(7);

        cQ.enqueue(10);
        cQ.enqueue(20);
        cQ.enqueue(30);
        cQ.enqueue(40);
        cQ.enqueue(50);
        cQ.enqueue(60);

        cQ.display();
        System.out.println();

        System.out.println("Deleted : " + cQ.dequeue());
        System.out.println("Deleted : " + cQ.dequeue());
        System.out.println();

        cQ.display();
        System.out.println();

        cQ.enqueue(70);
        cQ.enqueue(80);

        cQ.display();
    }
}
