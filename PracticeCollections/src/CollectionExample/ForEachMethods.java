package CollectionExample;

import java.util.*;

public class ForEachMethods {

    public static void main(String[] args) {
        List<String> list = Arrays.asList("Alice","Mike","John","Charlie","Bob");

        list.forEach(list1-> System.out.println(list1));

        System.out.println("--------------------------------");

        list.forEach(System.out::println);

        System.out.println("----------------------set----------------------");

        Set<String> set = new HashSet<>(Arrays.asList("Alice","Mike","John","Charlie","Bob"));

        set.forEach(set1-> System.out.println("Set : "+set1));

        set.forEach(System.out::println);

        System.out.println("-------------------Map-----------------------");

        Map<String,Integer> map = new HashMap<>();
        map.put("Alice",101);
        map.put("John",102);
        map.put("Mike",103);

        map.forEach((key,value)-> System.out.println(key+" | "+value));

        map.entrySet().forEach(entry-> System.out.println(entry.getKey()+"| "+entry.getValue()));
    }
}
