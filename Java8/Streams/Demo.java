package Java8.Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Demo {
    public static void main(String[] args) {
      List<Integer> list =  Arrays.asList(1,2,3,4,5,6,7,8);

      List<Integer> filteredList = list.stream().filter(x -> x % 2 == 0).collect(Collectors.toList());
        System.out.println(filteredList);

        Stream<Integer> stream = list.stream().filter(s -> s % 2 == 0);
        stream.forEach(System.out::println);

        List<Integer> list1 = filteredList.stream().map(x -> x + 10).collect(Collectors.toList());
        System.out.println(list1);

        List<Integer> list2 = list.stream().filter(x -> x > 2).map(x -> x / 2).toList();
        System.out.println(list2);

        // distinct();
        List<Integer> list3 = list.stream().filter(x -> x > 2).map(x -> x / 2).distinct().toList();

        // sorted();
        List<Integer> list4 = list.stream().filter(x -> x > 2).map(x -> x / 2).distinct().sorted().toList();

        // sorted(asc)
        List<Integer> list5 = list.stream().filter(x -> x > 2).map(x -> x / 2).distinct().sorted((a,b)-> (a - b)).collect(Collectors.toList());



        // sorted(desc)
        List<Integer> list6 = list.stream().filter(x -> x > 2).map(x -> x / 2).distinct().sorted((a,b) -> (b - a)).collect(Collectors.toList());


        // limit and skip

        List<Integer> list7 = list.stream().filter(x -> x > 3)
                .map(x -> x/3)
                .distinct()
                .limit(3)
                .skip(1)
                .collect(Collectors.toList());
        System.out.println(list7);


    }
}
