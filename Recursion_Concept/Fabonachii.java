package Recursion_Concept;
import java.util.*;

public class Fabonachii {
    
    public static void main(String[] args) {

        // Series(5);
        int size = 5;
        long result = usingRecursion(size);
        System.out.println(result);

        System.out.println("------------------------------");
        long[] memo = new long[size+1];
        Arrays.fill(memo, -1);
        long resultMemo = usingMemo(size, memo);
        System.out.println(resultMemo);
        
    }
    
    public static void Series(int n)
    {
        int firstNum = 0;
        int secondNum = 1;
        System.out.print(firstNum + " ");
        System.out.print(secondNum + " ");
        
        int  i = 0;
        while(i < n)
        {
            int  nextNum = firstNum + secondNum;
            firstNum = secondNum;
            secondNum = nextNum;
            i++;
            System.out.print(nextNum + " ");
        }

    }

    public static long usingRecursion(int n)
    {
        if(n <= 1)
            return n;

        long beforePrevious = usingRecursion( n - 2);
        long previous = usingRecursion(n - 1);
        long result = previous + beforePrevious;
        
        return result;
    }

    public static long usingMemo(int n , long[] memo)
    {
        if(n <= 1)
            return n;

        if(memo[n] != -1)
        {
            return memo[n];
        }

        long previous = usingMemo(n -1, memo);
        long beforePrevious = usingMemo(n -2, memo);
        long result = previous + beforePrevious;
        memo[n] = result;

        return result;
    }
}
