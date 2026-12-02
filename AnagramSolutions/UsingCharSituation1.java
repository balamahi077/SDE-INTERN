package AnagramSolutions;

public class UsingCharSituation1 {
    
    public static void main(String[] args) {

        char[] name1 = {'r','a','c','e','c','a','r'};
        char[] name2 = {'c','a','r','r','a','c','r'};

        boolean result = isAnagram(name1, name2);
        System.out.println(result);
        
    }

    public static boolean isAnagram(char[] name1, char[] name2)
    {
        boolean status = true;

        if(name1.length != name2.length)
        {
            status = false;
            return status;
        }

        int[] frequencyCount = new int[26];
        for(int i = 0; i < name1.length; i++)
        {
            frequencyCount[name1[i] - 'a']++;
            frequencyCount[name2[i] - 'a']--;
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
