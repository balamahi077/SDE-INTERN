package Array_Concept;

public class leetcode1281 {

    public static void main(String[] args) {

        int getResult = subtractProductAndSum(207);
        System.out.println(getResult);
        
    }

    public static int subtractProductAndSum(int num)
    {
        int productTotal = 1;
        int sumTotal = 0;

        while(num > 0)
        {
            int copyNum = num % 10;
            productTotal *= copyNum;
            sumTotal += copyNum;

            num = num / 10;
        }
        return productTotal - sumTotal;
    }
    
}
