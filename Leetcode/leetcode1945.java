
package Leetcode;

class leetcode1945{

    public static void main(String[] args) {

        int getResult = getLucky("leetcode" , 1);

        System.out.println(getResult);
        
    }

    public static int getLucky(String s, int k) {
        // String str = "";
        // for(int i = 0; i < s.length(); i++)
        // {
        //     char ch = s.charAt(i);
        //     int position = ch - 96;
        //     str = str.concat(Integer.toString(position));
        // }

        // int convertedNum = Integer.valueOf(str);
        // int sum = sumOfKTimes(convertedNum, k);
        // return sum;

        int sum = 0;
        for(int i = 0; i < s.length(); i++)
        {
            int position = s.charAt(i) - 'a' + 1;

            sum += (position / 10) + (position % 10);
        }

        return sumOfKTimes(sum, k);
    }

    public static int sumOfKTimes(int num, int k)
    {
        int sum = 0;
        while(true)
        {
            if(k == 0)
                return sum;

            if(k > 0)
            {
                sum += num % 10;
                num = num / 10;
            }
            if(num == 0)
            {
                num = sum;
                k--;
            }
        }
    }
}