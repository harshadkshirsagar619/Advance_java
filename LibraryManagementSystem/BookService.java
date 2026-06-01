package LibraryManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class BookService {

    List<Books> booksList = new ArrayList<>();

    List<BookTicket> bookTickets = new ArrayList<>();

    public BookService()
    {
        booksList.add(new Books(101,"The Alchemist","Paulo Coelho",450,50));
        booksList.add(new Books(102,"Rich Dad Poor Dad","Robert Kiyosaki",650,10));
        booksList.add(new Books(103,"Atomic Habits","James Clear",600,20));
        booksList.add(new Books(104,"Clean Code","Robert C. Martin",500,15));
        booksList.add(new Books(105,"Think and Grow Rich","Napoleon Hill",700,18));
        booksList.add(new Books(106,"Wings of Fire","A. P. J. Abdul Kalam",900,30));
        booksList.add(new Books(107,"The Psychology of Money","Morgan Housel",750,5));
    }

    public void viewAllBooks()
    {
        System.out.println("------------------All Books------------");

        for(Books books:booksList)
        {
            System.out.println(books);
        }
    }

    public void searchBook(String name)
    {
        List<Books> res = new ArrayList<>();

        for (Books book1 :booksList)
        {
            if(book1.getName().equalsIgnoreCase(name))
            {
                res.add(book1);
            }
        }
    }

    public void addBook(User user,int bookID,int countBook)
    {

        for(Books books : booksList)
        {
            if(books.getBook_id()==bookID)
            {
                if(books.addBooks(countBook))
                {
                    int totalPrice = books.totalPrice(countBook);
                    BookTicket bookTicket = new BookTicket (user,books,countBook,totalPrice);
                }else {
                    System.out.println("Not enough books are available");
                    return;
                }
            }
        }
    }
}
