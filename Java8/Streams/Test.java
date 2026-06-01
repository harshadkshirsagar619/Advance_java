package Java8.Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

// Generate stream ways

public class Test {
    public static void main(String[] args) {

        List<String> list = Arrays.asList("Apple","Banana","Cherry");
        Stream<String> Mystream = list.stream();

        String[] array = {"Alice","Bob","Mike","John"};
        Stream<String> stream = Arrays.stream(array);

        Stream<Integer> IntegerStream1 = Stream.of(1, 2, 3);
        System.out.println(IntegerStream1);

        Stream<Integer> stream1 = Stream.iterate(0,i -> i+1).limit(10);

        Stream<String> stringStream = Stream.generate(() -> "hello...").limit(5);
    }
}
