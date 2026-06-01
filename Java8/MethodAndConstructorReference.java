package Java8;

import java.util.Arrays;
import java.util.List;

public class MethodAndConstructorReference {

    // Method is static and if method is not static then create object of class
    public static void print(String s)
    {
        System.out.println(s);
    }

    public static void main(String[] args) {
        List<String> student = Arrays.asList("Alice","Bob","Mike","Chaelie","Joe");
        // student.forEach(x -> System.out.println(x));

        // Method Reference

        student.forEach(MethodAndConstructorReference::print);

        /*
        for (String i : student)
        {
            MethodAndConstructorReference::print;
        }

         */

        MethodAndConstructorReference m = new MethodAndConstructorReference();
        student.forEach(m::learn);
    }

    public void learn(String n)
    {
        System.out.println(n);
    }
}
