package CollectionExample;

import java.util.ArrayList;
import java.util.List;

public class StudentDemo {
    public static void main(String[] args) {


    int[] ids = {101,102,103,104,105};
    String[] names= {"Alice","Bob","John","Charlie","Mike"};
    String[] depts = {"Developer","Tester","Admin","Tester","Accountent"};

    List<Student> list = new ArrayList<>();
    for(int i = 0; i<=ids.length-1;i++)
    {

        Student student = new Student(ids[i],names[i],depts[i]);
        list.add(student);
    }

    for (Student student : list)
    {
        System.out.println(student.id+" | "+student.name+" | "+student.department);
    }

    }
}
