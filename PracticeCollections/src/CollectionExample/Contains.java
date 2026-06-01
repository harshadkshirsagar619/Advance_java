package CollectionExample;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Contains {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(11,22,33,44,55,66);

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the element to check Contain in array :");
        int ele = sc.nextInt();

        System.out.println(list.indexOf(66));
        System.out.println(list);
        if (list.contains(ele))
        {
            System.out.println("Element contain in List : ");
        }else {
            System.out.println("Element not contain");
        }
    }
}
