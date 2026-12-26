package Collections_Concept.HashSet_Concpet;

class leetcode771{

    public static void main(String[] args) {

        String jewels = "aA";
        String stones = "aAAbbb";

        System.out.println(numJewelsInStones(jewels, stones));
        
    }

    // To slove this problem i have 2 apporach 
    // 1) brute force
    // 2) using HashSet
    // in leetcode i slved using HashSet, but here i sloved brute force
                        

    public static int numJewelsInStones(String jewels, String stones)
    {
        int count = 0;

        for(int i = 0; i < jewels.length(); i++)
        {
            char ch1 = jewels.charAt(i);

            for(int j = 0; j < stones.length(); j++)
            {
                char ch2 = stones.charAt(j);
                if(ch1 == ch2)
                {
                    count++;
                }
            }
        }

        return count;
    }

}