package LibraryManagementSystem;

public class Books {

    private int book_id;

    private String name;

    private String author;

    private int price;

    private int totalBooks;

    private int availableBook;

    public Books(int book_id, String name, String author, int price, int totalBooks) {
        this.book_id = book_id;
        this.name = name;
        this.author = author;
        this.price = price;
        this.totalBooks = totalBooks;
        this.availableBook = totalBooks;
    }

    public int getBook_id() {
        return book_id;
    }

    public void setBook_id(int book_id) {
        this.book_id = book_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getTotalBooks() {
        return totalBooks;
    }

    public void setTotalBooks(int totalBooks) {
        this.totalBooks = totalBooks;
    }

    public int getAvailableBook() {
        return availableBook;
    }

    public void setAvailableBook(int availableBook) {
        this.availableBook = availableBook;
    }

    @Override
    public String toString() {
        return book_id+" |  "+name+" | "+author+ " |  "+price+" | "+availableBook;
    }

    public void cancelBook(int count)
    {
        availableBook= availableBook+count;
    }

    public boolean addBooks(int count)
    {
        if(count<=availableBook)
        {
            availableBook = availableBook - count;
            return true;
        }
        return false;
    }

    public int totalPrice(int count)
    {
        price = price*count;
        return price;
    }


}
