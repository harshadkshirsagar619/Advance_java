package CollectionExample;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class ArrayLists {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Employee> list = new ArrayList<>();

        while (true)
        {
            
            System.out.println("1. add element");
            System.out.println("2. display record");
            System.out.println("3. diplay all elements");
            System.out.println("4. update record");
            System.out.println("5. delete record");
            System.out.println("enter the choice");
            int choice= sc.nextInt();


            switch (choice)
            {
                case 1:
                    if (true) {
                        System.out.println("enetr the id :");
                        int id = sc.nextInt();
                        System.out.println("enter the name :");
                        String name = sc.next();
                        System.out.println("enter the department : ");
                        String dept = sc.next();
                        list.add(new Employee(id, name, dept));
                        System.out.println("do you wnt insett another records: (true / false)");
                        String choice1 = sc.next();
                    }
                    break;

                case 2:
                    System.out.println("Enter the dept to dipaly records");
                    String depts = sc.next();
                    for (Employee e : list)
                    {
                        if (e.department.equalsIgnoreCase(depts))
                        {
                            System.out.println("Id"+e.id+"| "+e.name+" | "+e.department);
                        }
                    }
                    break;

                case 3:
                    System.out.println("All elements from employes");
                    if (list.isEmpty())
                    {
                        System.out.println("List is empty");
                    }else
                    {
                        System.out.println("Details");
                        for (Employee e : list) {
                            System.out.println("Id" + e.id + "| " + e.name + " | " + e.department);
                        }
                    }
                    break;

                case 4:
                    System.out.println(list);
                    System.out.println("Enetr the id ");
                    int id = sc.nextInt();

                    for (Employee e : list)
                    {
                        if (e.id==id)
                        {
                            System.out.println("Enter the name to update");
                            String name = sc.next();
                            e.name=name;
                            System.out.println("Record Updated successfully");
                            break;
                        }
                    }
                    break;

                case 5:

                    Iterator<Employee> iterator = list.iterator();
                    System.out.println("Enetr the ID to delete record");
                    int ids = sc.nextInt();
                    while (iterator.hasNext())
                    {
                        Employee e = iterator.next();
                        if (e.id==ids)
                        {
                            iterator.remove();
                            System.out.println("Record Deleted Successfully");
                            break;
                        }
                    }
                default:
                    System.out.println("invalid choice");

            }

        }

    }
}
