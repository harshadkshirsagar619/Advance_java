package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Demo {

    public static void main(String[] args) {

        int[] arr = new int[5];

        int[] num = {11,22,33,44,55,66};

        System.out.println(num[2]);

        Scanner sc = new Scanner(System.in);
        for(int i = 0;i<arr.length;i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("-----------------------------------");

        for(int i = 0;i<= arr.length-1;i++)
        {
            System.out.print(arr[i] +" ");
        }

        System.out.println("------------------------------------------------");

        for(int a : arr)
        {
            System.out.print(a +" ");
        }
        String st = null;

        System.out.println(Arrays.toString(num));



    }
}
