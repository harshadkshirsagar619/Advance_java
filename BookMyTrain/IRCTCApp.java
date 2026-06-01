package BookMyTrain;


import java.util.List;
import java.util.Scanner;

public class IRCTCApp {

    private  final Scanner sc = new Scanner(System.in);

    private final UserService userService = new UserService();

    private final BookingService bookingService = new BookingService();

    public static void main(String[] args) {

        new IRCTCApp().start();
    }

    public void start()
    {

        while (true)
        {
            System.out.println("=======================Welcome to IRCTC App=======================");
            if(!userService.isLogging())
            {
                System.out.println("1. Register");
                System.out.println("2. Logging");
                System.out.println("3. Exits");
                System.out.println("Enter Your Choice");
                int choice = sc.nextInt();

                switch (choice)
                {
                    case 1 : register();
                            break;
                    case 2 : logging();
                            break;
                    case 3 : exitApp();
                            break;
                    default:
                        System.out.println("Invalid Choice");
                }
            }else {
                showUserMenu();
            }
        }
    }

    public void register()
    {
        System.out.println("Enter the Username : ");
        String username = sc.next();
        System.out.println("Enter the Password : ");
        String password = sc.next();
        System.out.println("Enter the FullName : ");
        sc.nextLine();
        String fullName = sc.nextLine();
        System.out.println("Enter the Contact : ");
        String contact = sc.next();

        userService.registerUser(username,password,fullName,contact);
    }

    public void logging()
    {

        System.out.println("Enter the Username : ");
        String username = sc.next();
        System.out.println("Enter the Password : ");
        String password = sc.next();

        userService.loginUser(username,password);
    }

    private void showUserMenu()
    {
        while (userService.isLogging())
        {
            System.out.println("------------------user Menu------------------");
            System.out.println("1. Search Train : ");
            System.out.println("2. Book Ticket : ");
            System.out.println("3. View My Ticket");
            System.out.println("4. Cancel Ticket");
            System.out.println("5. View All Train");
            System.out.println("6. LogOut");
            System.out.println("Enter Your Choice");
            int choice = sc.nextInt();

            switch (choice)
            {
                case 1:searchTrain();

                case 2:BookTicket();
                break;
                case 3:ViewMyTicket();
                break;
                case 4:CancelTicket();
                break;
                case 5:ViewAllTrain();
                break;
                case 6:userService.logoutUser();
                break;
                default:
                    System.out.println("Enter the valid Choice");
            }
        }
    }

    private void searchTrain()
    {
        System.out.println("Enter the Source station : ");
        String source = sc.next();
        System.out.println("Enter the Destination station : ");
        String destination = sc.next();

        List<Train> trains = bookingService.searchTrain(source,destination);
        if (trains.isEmpty())
        {
            System.out.println("No train Is found between : "+source +" And "+destination );
            return;
        }
        System.out.println("Train found");
        for (Train train:trains)
        {
            System.out.println(train);
        }

        System.out.println("Do you want to book ticket ? (Yes/No) ");
        String choice = sc.next();
        if(choice.equalsIgnoreCase("yes"))
        {
            System.out.println("Enter Train Id to Book");
            int trainId = sc.nextInt();
            System.out.println("Enter the number of Seats to Book : ");
            int seats = sc.nextInt();

            Ticket ticket = bookingService.bookTicket(userService.getCurrentUser(),trainId,seats);
            if(ticket!=null)
            {
                System.out.println("Booking Successfull");
                System.out.println(ticket);
            }
        }
        else {
            System.out.println("Returning To User Menu ");
        }
    }

    private void BookTicket()
    {
        System.out.println("Enter the Source station : ");
        String source = sc.next();
        System.out.println("Enter the Destination station : ");
        String destination = sc.next();
        List<Train> trains = bookingService.searchTrain(source,destination);
        if (trains.isEmpty())
        {
            System.out.println("No train availble for booking" );
            return;
        }
        System.out.println("Available trains");
        for (Train train : trains)
        {
            System.out.println(train);
        }

        System.out.println("Enter Train Id to Book");
        int trainId = sc.nextInt();
        System.out.println("Enter the number of Seats to Book : ");
        int seats = sc.nextInt();

        Ticket ticket = bookingService.bookTicket(userService.getCurrentUser(),trainId,seats);
        if(ticket!=null)
        {
            System.out.println("Booking Successfull");
            System.out.println(ticket);
        }

    }

    private void ViewMyTicket()
    {
       List<Ticket> ticketByUser = bookingService.getTicketByUser(userService.getCurrentUser());
       if(ticketByUser.isEmpty())
       {
           System.out.println("No Ticket booked ");
       }
       else {
           System.out.println("Your tickets : ");
           for (Ticket ticket : ticketByUser)
           {
               System.out.println(ticket);
           }
       }
    }

    private void CancelTicket()
    {
        System.out.println("Enter the Ticket Id : ");
        int ticketId= sc.nextInt();
        bookingService.cancelTicket(ticketId,userService.getCurrentUser());

    }

    private void ViewAllTrain()
    {
        bookingService.ListAllTrain();
    }


    private void exitApp()
    {
        System.out.println("Thanks for Using IRC app");
        System.exit(0);
    }
}
