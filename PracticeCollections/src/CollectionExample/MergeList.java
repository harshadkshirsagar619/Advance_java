package CollectionExample;

import java.util.ArrayList;
import java.util.List;

public class MergeList {
    public static void main(String[] args) {

        List<Integer> a1 = new ArrayList<>();
        for (int i = 10 ;i<=15;i++)
        {
            a1.add(i);
        }

        List<Integer> a2 = new ArrayList<>();
        for (int i = 100 ;i<=115;i++)
        {
            a2.add(i);
        }

        a1.addAll(a2);
        System.out.println("a1 list after merge : "+a1);

    }
}
