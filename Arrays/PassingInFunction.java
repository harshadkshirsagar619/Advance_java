package Arrays;

import java.util.Arrays;

public class PassingInFunction {
    public static void main(String[] args) {
        int[] num = {2,3,4,55,21,23};
        System.out.println(Arrays.toString(num));
        change(num);
        System.out.println(Arrays.toString(num));
    }

    public static void change(int[] arr)
    {
        arr[1]=1020;
    }
}
