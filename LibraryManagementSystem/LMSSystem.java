package LibraryManagementSystem;

import java.util.Scanner;

public class LMSSystem {

    Scanner sc = new Scanner(System.in);

    UserService userService = new UserService();

    public static void main(String[] args) {



        new LMSSystem().start();
    }

    public  void start()
    {
        while (true)
        {
            System.out.println("welcome");
            System.out.println("1. register");
            System.out.println("2. login");
            System.out.println("3. logout");
            System.out.println("Enetr the choice : ");
            int choice = sc.nextInt();

            switch (choice)
            {
                case 1: register();
                break;
                case 2 : login();
                break;
                case 3 : logout();
                break;
                default:
                    System.out.println("enter the valid choice");

            }
        }
    }

    public void register()
    {
        System.out.println("Enetr the user name :");
        String username = sc.next();
        System.out.println("Enter the Password : ");
        String password = sc.next();
        System.out.println("Enter the FullName : ");
        sc.nextLine();
        String fullName = sc.next();
        System.out.println("Enetr the contact : ");
        sc.nextLine();
        String contact = sc.next();

        userService.registerUser(username,password,fullName,contact);

    }

    public void login()
    {
        System.out.println("Enetr the user name :");
        String username = sc.next();
        System.out.println("Enter the Password : ");
        String password = sc.next();

        userService.LoginUser(username,password);

        
    }

    public void logout()
    {
        System.out.println("Thanks For Using Library Management System......");
        userService.loggingOut();
    }
}
