package Java8;

import java.util.function.Function;

public class FunctionDemo {
    public static void main(String[] args) {

        Function<String,String> function1 = s -> s.toUpperCase();
        Function<String,String> function2 = x -> x.substring(0,3);

        System.out.println(function1.andThen(function2).apply("Harshad"));

        Function<Integer,Integer> f1 = s -> s * 2;
        Function<Integer,Integer> f2 = x -> x * x * x;

        System.out.println(f1.andThen(f2).apply(3));
        System.out.println(f2.andThen(f1).apply(3));

        System.out.println("------------------------------------");

        System.out.println(f1.compose(f2).apply(3));
        System.out.println(f2.compose(f1).apply(3));
    }
}
