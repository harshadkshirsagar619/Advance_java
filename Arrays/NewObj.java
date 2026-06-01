package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class NewObj {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] name = new String[4];

        for(int i = 0;i<name.length;i++)
        {
            name[i] = sc.nextLine();
        }
        System.out.println(Arrays.toString(name));

        // Modify

        name[1] = "Harshad";
        System.out.println(Arrays.toString(name));
    }
}
