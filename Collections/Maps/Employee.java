package Collections.Maps;

import java.util.Comparator;

public class Employee implements Comparator<Employee> {
    int id;

    String name;

    String dept;

    public Employee()
    {

    }

    public Employee(int id, String name, String dept) {
        this.id = id;
        this.name = name;
        this.dept = dept;
    }


    @Override
    public int compare(Employee o1, Employee o2) {
        return o1.id - o2.id;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", dept=" + dept +
                '}';
    }
}
