package Java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class Functions {
    public static void main(String[] args) {
        Function<String,Integer> getLength = x -> x.length();
        System.out.println(getLength.apply("Harshad"));

        Function<String,String> function = x -> x.substring(0,3);
        System.out.println(function.apply("KumarSharma"));


        Function<List<student>,List<student>> studentWithVipAsPrefix = li -> {
            List<student> list = new ArrayList<>();
            for (student s : li)
            {
               if(function.apply(s.getName()).equalsIgnoreCase("vip"))
                {
                    list.add(s);
                }
            }
            return list;
        };

        student s1 = new student(2,"Vipul");
        student s2 = new student(2,"Viplav");
        student s3 = new student(2,"Arnav");
        List<student> students = Arrays.asList(s1,s2,s3);
        List<student>  result = studentWithVipAsPrefix.apply(students);
        System.out.println(result);
    }

    private static class student{

        private int id;
        private String name;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public student(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return "student{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    '}';
        }
    }
}
