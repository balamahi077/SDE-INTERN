package Collections_Concept.HashSet_Concpet;

import java.util.HashSet;

public class CommonElements {
    
    public static void main(String[] args) {

        int[] arr1 = {10,20,30,40,50};
        int[] arr2 = {30,40,60,70,80,90};

        System.out.println(commomElements(arr1, arr2));
        
    }

    public static HashSet<Integer> commomElements(int[] arr1, int[] arr2)
    {
        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> common = new HashSet<>();

        for(int value : arr1)
        {
            set.add(value);
        }

        for(int num : arr2)
        {
            if(set.contains(num))
            {
                common.add(num);
            }
        }

        return common;
    }
}
