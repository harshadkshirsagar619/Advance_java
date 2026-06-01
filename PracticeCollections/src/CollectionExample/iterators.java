package CollectionExample;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class iterators {
    public static void main(String[] args) {


        List<Integer> a1 = new ArrayList<>();
        for (int i = 10 ;i<=15;i++)
        {
            a1.add(i);
        }
/*
        Iterator<Integer> iterator = a1.iterator();
        while (iterator.hasNext())
        {
             Integer i = iterator.next();
            System.out.println(i);
        }

 */

        ListIterator<Integer> listIterator = a1.listIterator(a1.size());
        while (listIterator.hasPrevious())
        {

            System.out.println(listIterator.previous());
        }
    }
}
