package Java8;

    // Predicate -> Boolean valued function
    // function -> Operation function


import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Consumers {
    public static void main(String[] args) {

        Consumer<String> consumer = s -> System.out.println(s);
        consumer.accept("Vipul");
        int a = 10;
        Consumer<Integer> consumer1 = s -> System.out.println(a);
        consumer1.accept(55);

        Consumer<List<Integer>> listConsumer = x -> {
            for (Integer i : x)
            {
                System.out.println(i + 100);
            }
        };

        listConsumer.accept(Arrays.asList(2,3,4,5,2));

        System.out.println("========================================");

        Consumer<List<Integer>> li = x -> {
            for (Integer i : x)
            {
                System.out.println(i + 100);
            }
        };
        Consumer<List<Integer>> li2 = x -> {
            for (Integer i : x)
            {
                System.out.println(i + 100);
            }
        };

        Consumer<List<Integer>> list = li2.andThen(li);
        list.accept(Arrays.asList(1,2,3,4));
        //System.out.println(list.accept(1,2,3,4,5));
    }
}
