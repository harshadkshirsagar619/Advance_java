package Arrays;

public class ColNoFixed {
    public static void main(String[] args) {
        int[][] arr = {
                {4,3,2,5},
                {2,5},
                {3,5,9,0,2}
        };

        for (int i = 0; i< arr.length; i++)
        {
            for(int j = 0; j <arr[i].length; j++)
            {
                System.out.print(arr[i][j] +" ");
            }
            System.out.println();
        }
    }
}
