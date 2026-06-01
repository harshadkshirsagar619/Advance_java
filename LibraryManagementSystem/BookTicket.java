package LibraryManagementSystem;

public class BookTicket {

    private static int counter = 1001;
    private int bookTicketId;

    private User user;

    private Books books;

    private int bookPurchased;

    private int total_price;

    public BookTicket( User user, Books books, int bookPurchased,int total_price) {
        this.bookTicketId = counter++;
        this.user = user;
        this.books = books;
        this.bookPurchased = bookPurchased;
    }

    public static int getCounter() {
        return counter;
    }

    public static void setCounter(int counter) {
        BookTicket.counter = counter;
    }

    public int getBookTicketId() {
        return bookTicketId;
    }

    public void setBookTicketId(int bookTicketId) {
        this.bookTicketId = bookTicketId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Books getBooks() {
        return books;
    }

    public void setBooks(Books books) {
        this.books = books;
    }

    public int getBookPurchased() {
        return bookPurchased;
    }

    public void setBookPurchased(int bookPurchased) {
        this.bookPurchased = bookPurchased;
    }

    @Override
    public String toString() {
        return bookTicketId+" | "+user.getFullname()+" | author : "+books.getAuthor()+" | BookPurchased : "+bookPurchased+" | TotalPrice : "+total_price;
    }
}
