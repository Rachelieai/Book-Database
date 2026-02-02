
//Implementation of interface, allows the compareTo method to compare prices!
public class Book implements Comparable<Book> {
    // All characeristics of Book
    private String title;
    private String author;
    private int pageLength;
    private double price;

    // Initializes basic features of a book
    public Book(String title, String author, int pageLength, double price) {
        this.title = title;
        this.author = author;
        this.pageLength = pageLength;
        this.price = price;

    }

    // If the price isn't given, becuase a book provides all other aspects expecpt
    // the price, which is initilaized to 10 dollars
    public Book(String title, String author, int pageLength) {
        this.title = title;
        this.author = author;
        this.pageLength = pageLength;
        this.price = 10;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPageLength() {
        return pageLength;
    }

    public double getPrice() {
        return price;
    }

    // Tostring method prints the layout in which the books are displayed on the
    // terminal
    @Override
    public String toString() {
        return "Title: " + getTitle() + " by " + getAuthor() + ". " + getPageLength() + " pages-- $" + getPrice() + " ";
    }

    @Override
    public int compareTo(Book other) {
        return Double.compare(this.price, other.price);

    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Book other = (Book) obj;
        return this.title.equals(other.title) && this.author.equals(other.author);

    }

}
