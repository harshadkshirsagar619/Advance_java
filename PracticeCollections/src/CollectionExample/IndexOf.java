package CollectionExample;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class IndexOf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();

        for (int i =10;i<=15;i++)
        {
            list.add(i);
        }
        System.out.println(list);

        System.out.println("Enetr the element to replace");
        int a = sc.nextInt();
        if (list.contains(a))
        {
            System.out.println("enter the new element to replace : ");
            int b = sc.nextInt();
            int loc = list.indexOf(a);
            list.set(loc,b);
            System.out.println("element replaced");
            System.out.println(list);
        }else {
            System.out.println("invalid element");
        }
    }
}
