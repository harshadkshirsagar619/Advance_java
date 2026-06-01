package Collections.Lists;

// Same as list But without Random Access

import java.util.LinkedList;

public class LinkListDemo {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.add("Raj");
        list.add("Ram");
        list.add("Ravi");
        list.add("Kumar");
        list.add("Raj");

        System.out.println(list);

       String li =  list.getLast();
        System.out.println(li);

        String i1 = list.get(3);
        System.out.println(i1);

        list.add(2,"Harshad");
        System.out.println(list);

        for (int i = 0;i<=4;i++)
        {
            System.out.println(list.get(i)); // <- here internally loop is working from  i=0 from i = valur of i
        }
    }
}
