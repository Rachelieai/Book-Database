import java.util.ArrayList;

//This class does all the sorting, it stores the instance of book and its characteristics 
//into the Arraylist and prints via for loop. this prints out book which calles the toString
//method in book, printing it out in the toString format.
public class Sorting {
    private static ArrayList<Book> bookSorting;

    public Sorting() {
        bookSorting = new ArrayList<>();

    }

    // Add book to bookSorting ArrayList
    public void addBooks(Book book) {
        bookSorting.add(book);
    }

    public static ArrayList<Book> getBook() {
        return bookSorting;
    }

    // Displays books by calling book which calls the toString in the Book file.
    public static void displayBooks() {
        for (Book book : bookSorting) {
            System.out.println(book);
        }

    }

}
