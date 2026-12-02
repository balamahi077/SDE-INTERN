package Memoization_Concept;

public class ClimbStairsMemoization {
    
    public static void main(String[] args) {

        int[] memo = new int[]
        
    }

    
    public static int climbHelper(int step, int[] memo) {
        if (step <= 1) {
            return 1;                      // one way to stand on step 0 or 1
        }
        if (memo[step] != -1) {
            return memo[step];
        }
        int waysFromOneBelow = climbHelper(step - 1, memo);
        int waysFromTwoBelow = climbHelper(step - 2, memo);
        int totalWays = waysFromOneBelow + waysFromTwoBelow;
        memo[step] = totalWays;
        return totalWays;
    }
}
