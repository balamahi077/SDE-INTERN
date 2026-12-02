package Recursion_Concept;

public class PrintNumber {
    
    public static void main(String[] args) {

        System.out.println("Printting n to 1");
        printRecursionNTo1(9);

        System.out.println("Printting 1 to n");
        printRecursion1ToN(9);
        
    }

    public static void printRecursionNTo1(int n)
    {
        //Termination condition
        if(n == 0)
            return;

        // logic to handle the current data
        System.out.println(n);

        // Recursive call
        printRecursionNTo1(n-1);
    }

    public static void printRecursion1ToN(int n)
    {
        if(n == 0)
        {
            return;
        }

        printRecursion1ToN(n-1);

        System.out.println(n);
    }
}
