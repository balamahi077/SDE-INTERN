package Collections_Concept.HashMap_Concept;

import java.util.HashMap;

public class Anagram {
    
    public static void main(String[] args) {
        
        String str1 = "hibalakrishna";
        String str2 = "hibalakrishna";

        System.err.println(isAnagram(str1, str2));

    }
    public static boolean isAnagram(String str1 , String str2)
    {

        if(str1.length() != str2.length())
        {
            return false;
        }

        boolean result = true;

        HashMap<Character, Integer> str1Map = new HashMap<>();

        for(int i = 0; i < str1.length(); i++)
        {
            char ch = str1.charAt(i);
            if(str1Map.containsKey(ch))
            {
                int count = str1Map.get(ch);
                count++;
                str1Map.put(ch, count);
            }
            else
            {
                str1Map.put(ch, 1);
            }
        }

        // printting hashmap for str1
        for(char ch : str1Map.keySet())
        {
            System.err.println(ch + " --> " + str1Map.get(ch));
        }

        for(int i = 0; i < str2.length(); i++)
        {
            char ch = str2.charAt(i);
            if(!str1Map.containsKey(ch))
            {
                result = false;
                break;
            }
            else
            {
                int count = str1Map.get(ch);
                count--;
                str1Map.put(ch, count);
            }

        }


        if(result)
        {
            for(char ch : str1Map.keySet())
            {
                int count = str1Map.get(ch);
                if(count != 0)
                {
                    result = false;
                    break;
                }
            }
        }

        System.err.println("------------ After comparing ----------");
        // printting hashmap for str1
        for(char ch : str1Map.keySet())
        {
            System.err.println(ch + " --> " + str1Map.get(ch));
        }

        System.err.println("------------ Final Result ----------");

        return result;
    }
}
