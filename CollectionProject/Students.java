package CollectionProject;

import java.util.Comparator;

public class Students implements Comparator<Students> {

    int id;

    String name;

    String course;

    String address;

    public Students()
    {

    }

    public Students(int id, String name, String course, String address) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.address = address;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", course='" + course + '\'' +
                ", address='" + address + '\'' +
                '}';
    }

    @Override
    public int compare(Students o1, Students o2) {
        return o1.name.compareTo(o2.name);
    }
}
