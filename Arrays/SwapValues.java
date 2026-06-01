package Arrays;

import java.util.Arrays;

public class SwapValues {
    public static void main(String[] args) {

    // Swapping values in an Array

        int[] arr = {23,12,34,78,10};
        swap(arr,1,3);

        System.out.println(Arrays.toString(arr));
    }
    public static void swap(int[] arr,int index1,int index2)
    {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }
}
