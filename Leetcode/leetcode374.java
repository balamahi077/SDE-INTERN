package Leetcode;

// TC : O(log n)
// SP : O(1)

public class leetcode374 {
    
    public static void main(String[] args) {

        int getResult = guessNumber(10);

        System.out.println(getResult);
        
    }

    public static int guessNumber(int num)
    {
        int start = 1;
        int end = num;

        while(start <= end)
        {
            int mid = start + (end - start) / 2;
            int result = guess(mid);

            if(result == 0)
            {
                return mid;
            }
            else if(result == -1)
            {
                end = mid -1;;
            }
            else
            {
                start = mid +1;   
            }
        }
        return -1;
    }

    public static int guess(int num)
    {
        int pick = 6;

        if(num > pick)
        {
            return -1;
        }
        else if(num < pick)
        {
            return 1;
        }

        return 0;

    }

}
