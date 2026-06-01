package Collections.Maps;

import java.util.Collections;
import java.util.Comparator;
import java.util.TreeSet;

public class ComparatorDemoNews {
    public static void main(String[] args) {

        TreeSet<StudentDemo> studentDemos = new TreeSet<>(new StudentDemo());
        studentDemos.add(new StudentDemo(1,"Mike",45));
        studentDemos.add(new StudentDemo(122,"Rahul",75));
        studentDemos.add(new StudentDemo(3,"Ziya",46));
        studentDemos.add(new StudentDemo(54,"Karan",85));
        studentDemos.add(new StudentDemo(16,"Alice",95));
        studentDemos.add(new StudentDemo(87,"Bob",40));
        studentDemos.add(new StudentDemo(9,"Mike",65));

       // System.out.println(studentDemos);

        System.out.println("---------------------------------------------");

        Comparator<StudentDemo> byRoll = (s1,s2)-> s1.roll - s2.roll;
        //Collections.sort(byRoll);
        studentDemos.stream().sorted(byRoll);
        System.out.println(studentDemos);
        Comparator<StudentDemo> studentComparator = Comparator.comparing(StudentDemo::getRoll).thenComparing(StudentDemo::getName);
        studentDemos.stream().sorted(studentComparator);
        System.out.println(studentDemos);
    }
}

class StudentDemo implements Comparator<StudentDemo>
{
    int roll;

    String name;

    int marks;

    public StudentDemo()
    {

    }

    public StudentDemo(int roll, String name, int marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "StudentDemo{" +
                "roll=" + roll +
                ", name='" + name + '\'' +
                ", marks=" + marks +
                '}';
    }

    @Override
    public int compare(StudentDemo o1, StudentDemo o2) {
        return o1.name.compareTo(o2.name);
    }

    public int getRoll() {
        return roll;
    }

    public void setRoll(int roll) {
        this.roll = roll;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }
}
