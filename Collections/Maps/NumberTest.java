package Collections.Maps;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NumberTest {
    public static void main(String[] args) {
        List<NumberDemo> num = new ArrayList<>();

        num.add(new NumberDemo(10));
        num.add(new NumberDemo(5));
        num.add(new NumberDemo(100));
        num.add(new NumberDemo(1));
        num.add(new NumberDemo(32));

        System.out.println(num);

        Collections.sort(num);
        System.out.println(num);
    }
}
