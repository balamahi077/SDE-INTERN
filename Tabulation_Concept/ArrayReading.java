package Tabulation_Concept;

public class ArrayReading {
    
    public static void main(String[] args) {
        int n = 6;
        int[] arr = new int[n];
        arr[0] = 1;
        arr[1] = 3;
        arr[2] = 5;
        arr[3] = 3;
        arr[4] = 3;
        arr[5] = 1;

        // findDuplicate(arr);

        // findDuplicateElements(arr);

        findDuplicateUsingSameArray(arr);
    }

    public static void findDuplicate(int[] arr) {
        
        int[] frequency = new int[arr.length +1];

        for(int i = 0; i < arr.length; i++)
        {
            frequency[arr[i]]++;
        }

        for(int i = 0; i < frequency.length; i++)
        {
            if(frequency[i] > 1)
            {
                System.out.println(i);
            }
        }

    }

    public static void findDuplicateElements(int[] arr)
    {
        boolean[] status = new boolean[arr.length +1];
        for(int i = 0; i < arr.length; i++)
        {
            if(status[arr[i]] == true )
            {
                System.out.println("Duplicate Found " + arr[i]);
            }
            
            status[arr[i]] = true;
        }


    }

    public static void findDuplicateUsingSameArray(int[] arr)
    {

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] < 0)
            {
                if (arr[arr[i] * -1] < 0)
                    System.out.println(arr[i] * -1);
                else
                    arr[arr[i] * -1] = arr[arr[i] * -1] * -1;
            }
            else
            {
                if (arr[arr[i]] < 0)
                    System.out.println(arr[i]);
                else
                    arr[arr[i]] = arr[arr[i]] * -1;
            }

        }
    }
}
