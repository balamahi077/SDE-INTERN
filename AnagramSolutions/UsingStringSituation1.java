package AnagramSolutions;

public class UsingStringSituation1 {

    public static void main(String[] args) {

        String name1 = "racecar";
        String name2 = "carra";

        boolean getIsAnagramStatus = isAnagram(name1, name2);

        System.out.println("Is anagram = " + getIsAnagramStatus);

        
        
    }

    public static boolean isAnagram(String name1String , String name2String)
    {
        boolean status = true;

        if(name1String.length() != name2String.length() )
        {
            status = false;
            return status;
        }

        int[] frequencyCount = new int[26];
        for(int i = 0; i < name1String.length(); i++)
        {
            frequencyCount[name1String.charAt(i) - 'a']++;
            frequencyCount[name2String.charAt(i) - 'a']--;
        }

        for(int value : frequencyCount)
        {
            if(value != 0)
            {
                status = false;
                return status;
            }
        }
        return status;
    }


    
}
