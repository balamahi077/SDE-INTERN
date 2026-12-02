package Array_Concept;

public class leetcode13 {
    
    public static void main(String[] args) {

        // int getResult = findRomanValue("MCMXCIV");
        // int getResult = findRomanValue1("MCDLXXVI");
        int getResult = findRomanValue1("VI");
        
        System.out.println(getResult);
        
    }

    public static int findRomanValue(String s)
    {
        int count = 0;

        if(s.length() == 2)
        {
            int fvalue = findSymbolIdxValue(s.charAt(0));
            int svalue = findSymbolIdxValue(s.charAt(1));
            if(svalue > fvalue)
            {
                int value = svalue - fvalue;
                count += value;
            }
            else
            {
                count += (fvalue + svalue);
            }
            return count;
        }

        char fchar = s.charAt(0);
        count += findSymbolIdxValue(fchar);

        for(int  i = 1; i < s.length()-1; i+=2)
        {
            char ch1 = s.charAt(i);
            char ch2 = s.charAt(i+1);

            int fvalue = findSymbolIdxValue(ch1);
            int svalue = findSymbolIdxValue(ch2);

            if(svalue > fvalue)
            {
                int value = svalue - fvalue;
                count += value;
            }
            else
            {
                count += (fvalue + svalue);
            }
        }
        int last = s.length();
        char lastChar = s.charAt(last-1);
        if(last-1 % 2 != 0)
        {
            count += findSymbolIdxValue(lastChar);
        }
        return count;
    }

    public static int findRomanValue1(String s)
    {
        int count = 0;

        for (int i = 0; i < s.length(); i++) {

            int current = findSymbolIdxValue(s.charAt(i));

            if (i + 1 < s.length()) {

                int next = findSymbolIdxValue(s.charAt(i + 1));

                if (current < next) {
                    count -= current;
                }
                else {
                    count += current;
                }

            }
            else {
                count += current;
            }
        }

        return count;
    }
    public static int findSymbolIdxValue(char c)
    {
        switch(c) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
        }

        return 0;
    }
}
