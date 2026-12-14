package Collections_Concept.HashSet_Concpet;

import java.util.HashSet;

public class CheckArrayContainDuplicate {
    
    public static void main(String[] args) {

        int[] arr = {10,5,15,20,10};

        boolean getResult = containsDuplicate(arr);

        System.out.println(getResult);
        
    }

    public static boolean containsDuplicate(int[] arr)
    {
        HashSet<Integer> seen = new HashSet<>();

        for(int value : arr)
        {
            if(!seen.add(value))
                return true;
        }
        return false;
    }
}
