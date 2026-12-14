package Collections_Concept.HashSet_Concpet;

import java.util.HashSet;

public class DuplicateValues {

    public static void main(String[] args) {

        int[] arr = {10,20,30,10,40,20,50};

        System.out.println(removeDuplicateValues(arr));
        
    }

    public static HashSet<Integer> removeDuplicateValues(int[] arr)
    {

        HashSet<Integer> set = new HashSet<>();

        for(int value : arr)
        {
            set.add(value);
        }

        return set;
    }
    
}
