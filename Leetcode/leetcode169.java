package Leetcode;

import java.util.HashMap;
import java.util.Map;

class leetcode169
{
    public static void main(String[] args) {

        int[] arr = {2,2,1,1,1,2,2};

        System.out.println(findMajorityElement(arr));
        
    }

    // brute force using pointer

    /*
                public int majorityElement(int[] nums) {
                    int cnt = 0, element = 0;
                    for (int i = 0; i < nums.length; i++) {
                        if (cnt == 0) {
                            element = nums[i];
                            cnt++;
                            continue;
                        }
                        if (nums[i] == element)
                            cnt++;
                        else
                            cnt--;
                    }
                    return element;
                }
    

    */

    public static int findMajorityElement(int[] nums)
    {
        HashMap<Integer,Integer> hmm = new HashMap<>();

        for(int num : nums)
        {
            hmm.put(num, hmm.getOrDefault(num,0) +1);
        }

        
        for(Map.Entry<Integer,Integer> entry : hmm.entrySet())
        {
            if(entry.getValue() > nums.length / 2)
                return entry.getValue();
        }
        
        return -1;
    }
}