package Leetcode;

public class leetcode1768 {

    public static void main(String[] args) {

        String word1 = "ab";
        String word2 = "pqrs";

        String getResult = mergeString(word1, word2);

        System.out.println(getResult);
        
    }

    public static String mergeString(String word1, String word2)
    {

        StringBuffer sb = new StringBuffer();

        if(word1.length() == 0)
            return word2;
        if(word2.length() == 0)
            return word1;

        int i=0;
        int j=0;

        while(true)
        {
            if(i < word1.length())
            {
                sb.append(word1.charAt(i));
                i++;
            }
            if(j < word2.length())
            {
                sb.append(word2.charAt(j));
                j++;
            }
            if((i+j) == word1.length()+word2.length())
                break;
        }
        return sb.toString() ;
    }
    
}
