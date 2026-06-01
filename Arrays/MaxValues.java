package Arrays;

import java.util.Arrays;

public class MaxValues {
    public static void main(String[] args) {

        // Maximum Values in Array

        int[] arr = {23,12,34,78,10};

        System.out.println(max(arr));
        System.out.println(min(arr));

        System.out.println("Range Max : "+rangeMAx(arr,0,2));

        //System.out.println(Arrays.toString(arr));

    }
    public static int max(int[] arr)
    {
        int max = arr[0];
        for (int i = 1;i< arr.length;i++)
        {
            if(max < arr[i]){
                max = arr[i];
            }
        }
        return max;
    }

    public static int min(int[] arr)
    {
        int max = arr[0];
        for (int i = 1;i< arr.length;i++)
        {
            if(max > arr[i]){
                max = arr[i];
            }
        }
        return max;
    }

    // from this Range find Max Value

    public static int rangeMAx(int[] arr,int start,int end)
    {
        int max = arr[0];
        for (int i = start ; i <= end ; i++)
        {
            if(max < arr[i]){
                max = arr[i];
            }
        }
        return max;
    }

}
