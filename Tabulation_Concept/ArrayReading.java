package Tabulation_Concept;

public class ArrayReading {
    
    public static void main(String[] args) {
        int n = 6;
        int[] arr = new int[n];
        arr[0] = 1;
        arr[1] = 3;
        arr[2] = 2;
        arr[3] = 3;
        arr[4] = 6;
        arr[5] = 6;

        findDuplicate(arr);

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
}
