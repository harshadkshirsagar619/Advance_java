package CollectionProject;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StudentAttendanceSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Students> list = new ArrayList<>();

        Students s1 = new Students(1,"Alice","Java","Pune");
        Students s2 = new Students(2,"Mike","DSA","Mumbai");
        Students s3 = new Students(3,"John","Python","Kolhapur");
        Students s4 = new Students(4,"Charlie",".Net","Sangli");
        Students s5 = new Students(5,"Bob","Java","Satara");
        Students s6 = new Students(6,"Bob","Java","Mumbai");
        Students s7 = new Students(7,"Kumar","DSA","Pune");

        list.add(s1);
        list.add(s2);
        list.add(s3);
        list.add(s4);
        list.add(s5);
        list.add(s6);
        list.add(s7);

        /*
        System.out.println(list);

        System.out.println("================================================");

        System.out.println(list.get(1));

        System.out.println(list.remove(3));

        System.out.println("Total Student : "+list.size());





        for (Students s :list)
        {
            System.out.println(s);
        }

         */

        System.out.println("--------------------Print All Students-----------------------");

        Iterator<Students> i = list.iterator();

        while (i.hasNext())
        {
            Students s = i.next();
            System.out.println(s);
        }

        System.out.println("-----------------------Search Student By ID-------------------------");

        System.out.println("Enter the ID of student to search : ");
        int std_id = sc.nextInt();

        ListIterator<Students> li = list.listIterator();

        while (li.hasNext())
        {
            Students x = li.next();
            if(x.id == std_id)
            {
                System.out.println(x);
            }

        }


        System.out.println("--------------------------Count Students From Mumbai----------------------------");

        System.out.println("Enter the Student Address / City : ");
        String city = sc.next();

        ListIterator<Students> listIterator = list.listIterator();


        int count = 0;
        while (listIterator.hasNext())
        {
            Students s = listIterator.next();
            if(s.address.equals(city))
            {
                System.out.println(s);
                count++;
            }
        }
        System.out.println("The student in : "+city + " , count : "+count);


        System.out.println("--------------------------------Count Students Course Wise-------------------");

        System.out.println("Enetr the Course name to count the Students : ");
        String course = sc.next();

        ListIterator<Students> listIterator1 = list.listIterator();
        int count1 = 0;
        while (listIterator1.hasNext())
        {
            Students s = listIterator1.next();
            if(s.course.equals(course))
            {
                count1++;

            }
        }
        System.out.println("The Course : "+course +" Student Count : "+count1);

        System.out.println("---------------------------Remove Student By ID-------------------------");

        int studentid = 2;

        list.removeIf(s -> s.id == studentid);
        System.out.println(list);

        System.out.println("------------------------Sort Students By Name---------------------");

        Collections.sort(list,new Students());
        System.out.println(list);

        System.out.println("========================Get student by java using stream==================");

        List<String> java = list.stream().filter(s -> s.course.equalsIgnoreCase("java")).map(s -> s.address.replace("Mumbai","Delhi")).collect(Collectors.toList());
        System.out.println(java);
    /*
        System.out.println("---------------------BackWord Data--------------------------------");

        ListIterator<Students> li = list.listIterator(list.size());

        while (li.hasPrevious())
        {
            //Students b = li.previous();
            System.out.println(li.previous());
        }
    */

    }

}
