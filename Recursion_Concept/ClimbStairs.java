package Recursion_Concept;

public class ClimbStairs{

    public static void main(String[] args) {
        
        int result = climbStairsRecursive(6);
        System.out.println(result);

        long getResult = getTotalWaysOfStairs(6);
        System.out.println(getResult);
    }
    
    public static int climbStairsRecursive(int step) {
        if (step <= 1) {
            return 1;                      // one way to stand on step 0 or 1
        }
        int waysFromOneBelow = climbStairsRecursive(step - 1);
        int waysFromTwoBelow = climbStairsRecursive(step - 2);
        int totalWays = waysFromOneBelow + waysFromTwoBelow;
        return totalWays;
    }

    public static long getTotalWaysOfStairs(int n)
    {
        if(n == 0)
            return 0;

        if(n == 1)
            return 1;

        long[] arr = new long[n +1];
        arr[0] = 1;
        arr[1] = 1;

        for( int i = 2; i <= n; i++)
        {
            arr[i] = arr[i-1] + arr[i-2];
        }

        return arr[n];
    }
}
