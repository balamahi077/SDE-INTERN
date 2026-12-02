package TwoD_Array;

public class Multiplcation {
    
    public static void main(String[] args)
    {

        String str = "Bala";
        char[] arr = str.toCharArray();
        str.

        int[][] A = new int[][]{
                                {3,5,9},
                                {7,4,3},
                                {1,8,4}
        };

        int[][] B = new int[][]{
                                {1,0,0},
                                {0,1,0},
                                {0,0,1}
        };

        Multiplcation ml = new Multiplcation();
        int[][] getResult = ml.multiplcationMatrix(A, B);

        for(int i = 0; i < getResult.length; i++)
        {
            for(int j = 0; j < getResult[i].length; j++)
            {
                System.out.print(getResult[i][j] + " ");
            }
            System.out.println();
        }

    }

    int[][] multiplcationMatrix(int[][] A, int[][] B)
    {
        int[][] result = new int[A[0].length][B.length];

        if(A.length != B[0].length)
            return new int[0][0];

        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0; j < A[i].length; j++)
            {
                for(int k = 0; k < A.length; k++)
                {
                    result[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        return result;
    }
}
