package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

public class PredicateFunctions {
    public static void main(String[] args) {

        Predicate<Integer> salary = x -> x > 10000;

        System.out.println(salary.test(155000));

        Predicate<Integer> isEven = x -> x % 2 == 0;
        List<Integer> number = Arrays.asList(1,2,3,4,5,6);
        for (Integer i : number)
        {
            if (isEven.test(i))
            {
                System.out.println(i);
            }
        }

        Predicate<String> startWithLetterV = x -> x.toLowerCase().charAt(0) == 'v';

        System.out.println(startWithLetterV.test("Vipul"));

        Predicate<String> EndWithLetterV = x -> x.toLowerCase().charAt(x.length()-1) == 'l';
        Predicate<String> end = startWithLetterV.and(EndWithLetterV);

        System.out.println(end.test("Vipil"));


        Predicate<Integer> sum = x -> x + 4 == 6;
        Predicate<Integer> sum2 = x -> x + 2 == 6;

        Predicate<Integer> predicate = sum.and(sum2);

        System.out.println(predicate.test(2));

        Predicate<Integer> predicate1 = sum.or(sum2);
        System.out.println(predicate1.test(4));

        System.out.println(sum.negate().test(3));

        System.out.println("==========================================================");

        Student student = new Student("Harshad",1);
        Student student1 = new Student("Ram",2);

        Predicate<Student> p1 = x -> x.getId() > 1;
        System.out.println(p1.test(student));

        Predicate<Object> predicate2 = Predicate.isEqual("Ram");
        System.out.println(predicate2.test("R"));
    }

    private static class Student{
        String name ;
        int id;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public Student(String name, int id) {
            this.name = name;
            this.id = id;
        }
    }
}
