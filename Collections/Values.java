package Collections;

public class Values {
    public static void main(String[] args) {

        Integer i = Integer.valueOf("1234");
        System.out.println(i);

        int a = Integer.parseInt("1233");
        System.out.println(a);

         boolean b = Boolean.parseBoolean("true");
        System.out.println(b);

        Integer c = -128; // Range is (-128 to 127)
        Integer d = -128;
        System.out.println(c==d);

        Integer x = 1234;
        Integer y = 1234;
        System.out.println(x.equals(y));

    }
}
