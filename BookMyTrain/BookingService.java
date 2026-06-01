package BookMyTrain;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BookingService {

    private List<Train> trainList = new ArrayList<>();
    private List<Ticket> ticketList = new ArrayList<>();

    public BookingService()
    {
        trainList.add(new Train(101,"Rajdhani Express","Delhi","Mumbai",60));
        trainList.add(new Train(102,"Koyana Express","Delhi","Nagpur",90));
        trainList.add(new Train(103,"Tejas Express","Delhi","Mumbai",30));
        trainList.add(new Train(104,"VandeBharat Express","Delhi","Kolkata",40));
        trainList.add(new Train(105,"Krishna Express","Delhi","Chennai",60));
        trainList.add(new Train(106,"Rajdhani Express","Delhi","Goa",60));
        trainList.add(new Train(107,"Gatiman Express","Delhi","Jaipur",50));
    }

    public List<Train> searchTrain(String source,String destination)
    {
        List<Train> res = new ArrayList<>();
        for(Train train:trainList)
        {
            if(train.getSource().equalsIgnoreCase(source) && train.getDestination().equalsIgnoreCase(destination))
            {
                res.add(train);
            }
        }
        return res;
    }

    public Ticket bookTicket(User user,int trainId,int seatCount)
    {
        for (Train train : trainList)
        {
            if(train.getTrainId()==trainId)
            {
                if(train.bookSeats(2))
                {
                    Ticket ticket = new Ticket(user,train,seatCount);
                    ticketList.add(ticket);
                    return ticket;
                }else {
                    System.out.println("Not enough seats are available");
                    return null;
                }
            }
        }
        System.out.println("Train Id not found");
        return  null;
    }

    public List<Ticket> getTicketByUser(User user)
    {
        List<Ticket> list = new ArrayList<>();
        for(Ticket ticket : ticketList)
        {
            if(ticket.getUser().getUsername().equalsIgnoreCase(user.getUsername()))
            {
                list.add(ticket);
            }
        }
        return list;
    }

    public boolean cancelTicket(int ticketId,User user)
    {
        Iterator<Ticket> iterator = ticketList.iterator();

        while (iterator.hasNext())
        {
            Ticket ticket = iterator.next();
            if(ticket.getTicketId()==ticketId && ticket.getUser().getUsername().equalsIgnoreCase(user.getUsername()))
            {
                Train train = ticket.getTrain();
                train.cancelSeat(ticket.getSeatBooked());
                iterator.remove();
                System.out.println("Ticket : "+ticketId + " Cancelled Successfully");
                return true;
            }
        }
        System.out.println("Ticket Not found");
        return false;
    }

    public void ListAllTrain()
    {
        System.out.println("List of All Train...");
        for (Train train : trainList)
        {
            System.out.println(train);
        }
    }
}
