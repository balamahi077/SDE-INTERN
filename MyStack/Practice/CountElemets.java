package MyStack.Practice;

public class CountElemets {
    
    public static void main(String[] args) {

        int[] array = new int[]{10,20,5,0,4,45,41};

        int getResult = CountNoElements(array);

        
        System.out.println("Number of Elements : " + getResult);
    }

    public static int CountNoElements(int[] arr)
    {
        Stack stack = new Stack(arr.length);
        int countElements = 0;

        for(int i = 0; i < arr.length -1; i++)
        {
            int value = arr[i];
            stack.push(value);
            countElements++;
        }
        return countElements;
    }
}
