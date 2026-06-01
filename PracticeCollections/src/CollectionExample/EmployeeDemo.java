package CollectionExample;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class EmployeeDemo {

    public static void main(String[] args) {

        List<Employee> list1 = new ArrayList<>();

        list1.add(new Employee(101,"Harshad","Admin"));
        list1.add(new Employee(102,"Alice","AutoTester"));
        list1.add(new Employee(103,"Mike","Tester"));
        list1.add(new Employee(104,"John","Developer"));

        for (Employee employee : list1)
        {
            System.out.println(employee);
        }

        Iterator<Employee> iterator = list1.iterator();
        while (iterator.hasNext()) {
            Employee e = iterator.next();
            if (e.name.equals("Harshad"))
            {
                iterator.remove();
            }else {
                System.out.println(e.id +" | "+e.name+" | "+e.department);
            }
        }
    }
}
