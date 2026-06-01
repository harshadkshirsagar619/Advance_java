package Arrays;

import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {

        int[] arr = {23,24,56,267,89,212};


      /*  for(int i = arr.length-1;i>=0;i--)
        {
            System.out.print(arr[i] +" ");
        }
       */

        System.out.println("-----------------------------------------------");
        int[] arr1 = reverse(arr);
        System.out.println(Arrays.toString(arr1));
    }

    public static int[] reverse(int[] num)
    {
        int start = 0;
        int end = num.length - 1;

        while (start < end)
        {
            swap(num,start,end);
            start++;
            end--;
        }
        return num;
    }

    public static void swap(int[] arr,int index1,int index2)
    {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }
}
