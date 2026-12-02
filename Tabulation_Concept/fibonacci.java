package Tabulation_Concept;

public class fibonacci {
    
    public static void main(String[] args) {

        int result = fibonacciUsingTabulation(6);

        System.out.println(result);

        long getResult = getTotalWaysOfStairs(6);
        System.out.println(getResult);
        
    }

    // top down approach
    public static int fibonacciUsingTabulation(int n)
    {
        int[] arr = new int[n+1];
        arr[0] = 0;
        arr[1] = 1;

        for(int i = 2; i <= n; i++)
        {
            arr[i] = arr[i-1] + arr[i-2];
        }
        return arr[n];
    }


}
