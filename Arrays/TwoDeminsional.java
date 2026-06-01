package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class TwoDeminsional {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] num = new int[3][3];

        int[][] arr = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };

       // System.out.println(Arrays.toString(num));

        for (int i = 0 ; i<= num.length-1 ; i++)
        {
            for(int j = 0 ; j<= num[i].length-1 ; j++)
            {
                num[i][j] = sc.nextInt();
            }
        }
        System.out.println("----------------------------");
        for (int i = 0 ; i<= num.length-1 ; i++)
        {
            for(int j = 0 ; j<= num[i].length-1 ; j++)
            {
                System.out.print(num[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("------------------------------------");


        for (int i = 0 ; i <= num.length-1 ; i++)
        {
                System.out.println(Arrays.toString(num[i]));
        }

        System.out.println("----------------------------------");


        for(int[] a : num)
        {
            System.out.println(Arrays.toString(a));
        }
    }
}
