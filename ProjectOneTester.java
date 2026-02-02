a/* The purpose of this project is to be able to maintain and manage a book collection efficiently.
 * Managing a book collection for selling purposes requires an organized way to sort, categorize, 
 * and display different books, as it can become overwhelming as the collection grows. 
 * 
 * This book manager helps sellers properly differentiate between hardcopy books and digital formats 
 * such as PDFs and EPUBs. Additionally, sorting is based on price, which allows for ease when 
 * looking for books across all budget ranges. The user can see a list of all the books before sorting, 
 * and after sorting by either ascending and descending, providing versatility in viewing options.
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ProjectOneTester {
    public static void main(String[] args) {
        // Scanner method allows for user input
        Scanner input = new Scanner(System.in);

        // Creates instance of sorting class
        Sorting sort = new Sorting();

        // Page numbers may not be accurate- simply a test. This adds all books to an
        // ArrayList to be sorted
        Book book1 = new Book("Percy Jackson", "Rick Riordan", 237, 23.50);
        sort.addBooks(book1);
        Book book2 = new Book("Atomic Habits", "James Clear", 374, 25.50);
        sort.addBooks(book2);
        Ebook book3 = new Ebook("The Bible", "The disciples", 1500, "PDF");
        sort.addBooks(book3);
        Ebook book4 = new Ebook("The Hitchhiker's Guide To The Galaxy", "Douglas Adams", 208, 17.50, "EPUB");
        sort.addBooks(book4);
        Book book5 = new Book("Ancient Aztec Text", "Unkown", 2000, 200.75);
        sort.addBooks(book5);
        Book book6 = new Book("Percy Jackson", "Rick Riordan", 237, 23.50);

        // Testing equals
        System.out.println(book1.equals(book6));

        // Prints what is in stock in the temrinal, unordered
        System.out.println("What is in stock today:\n");
        Sorting.displayBooks();

        // Asks the user for input in the way they want to sort it by price
        System.out.println("How would you like to sort by price?\n1. Ascending\n2. Descending");
        int userChoice; // Initialize variable sued in the if-statements
        String choice = input.nextLine(); // This is in order to parse an integer, and use try/catch
        ArrayList<Book> books = Sorting.getBook(); // gets collection of books
        Collections.sort(books); // Sorts the books (not yet)

        // I tried to implement the java version of try/except that we learned in
        // CPS109, this checks to see if
        // user inputed a valid number, if it is not a number, the exception error is
        // raised and the sentance
        // printed is "Invalid choice, please choose a number."
        try {
            userChoice = Integer.parseInt(choice);
            if (userChoice == 1) {
                System.out.println("Books sorted by ascending order:");
                for (Book book : books) {
                    System.out.println(book);
                }
            } else if (userChoice == 2) {
                System.out.println("Books sorted by descending price");
                Collections.sort(books, Collections.reverseOrder()); // Reverses the order
                for (Book book : books) {
                    System.out.println(book);
                }
            } else {
                System.out.println("You did not input a number above.");
                System.exit(0);
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid choice, please choose a number.");
        }

        input.close();
    }

}
