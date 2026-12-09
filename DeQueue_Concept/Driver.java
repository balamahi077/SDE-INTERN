package DeQueue_Concept;

public class Driver {

    public static void main(String[] args) {
        
        DeQueueUsingArray dq = new DeQueueUsingArray(5);

        System.out.println("Insert at rear");

        dq.insertFromRear(10);
        dq.insertFromRear(20);
        dq.insertFromRear(30);

        System.out.println();

        System.out.println("Insert Front");

        dq.insertFront(5);
        dq.insertFront(2);
        
        System.out.println();

        dq.display();

        System.out.println();

        System.out.println("Delete front : " + dq.deleteFromFront());

        dq.display();

        System.out.println();

        System.out.println("Delete from Rear : " + dq.deleteFromRear());

        dq.display();

        System.out.println();

        System.out.println("Insert rear");
        dq.insertFromRear(40);
        dq.display();

        System.out.println();
        
        System.out.println("Insert Front");
        dq.insertFront(1);
        dq.display();
    }
    
}
