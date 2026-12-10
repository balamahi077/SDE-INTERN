package Collections_Concept.ArrayList_Concept;

public class TestingStack {
    
    public static void main(String[] args) {
        

        ImplStackUsingArrayList stk = new ImplStackUsingArrayList(5);

        System.err.println(stk.pop());
        System.err.println(stk.peek());

        stk.push(1);
        stk.push(2);
        stk.push(3);
        stk.push(4);
        stk.push(5);
        stk.push(6);
        stk.push(7);
        stk.push(8);

        stk.display();

        stk.pop();
        System.err.println();

        stk.display();
        
    }
}
