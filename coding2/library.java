import java.util.*;

class Book {
    int book_id;
    String title, author, availability_status;
    float price;
}

public class library {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of books: ");
        int n = sc.nextInt();
        sc.nextLine();

        Book[] books = new Book[n];

        // Input book details
        for (int i = 0; i < n; i++) {
            books[i] = new Book();

            System.out.println("\nEnter details for Book " + (i + 1) + ":");

            System.out.print("Book ID: ");
            books[i].book_id = sc.nextInt();
            sc.nextLine();

            System.out.print("Title: ");
            books[i].title = sc.nextLine();

            System.out.print("Author: ");
            books[i].author = sc.nextLine();

            System.out.print("Price: ");
            books[i].price = sc.nextFloat();
            sc.nextLine();

            System.out.print("Availability Status (Available/Issued): ");
            books[i].availability_status = sc.nextLine();
        }

        // Display book records
        System.out.println("\n--- Library Book Records ---");

        System.out.printf("%-10s %-25s %-20s %-10s %-15s%n",
                "Book ID", "Title", "Author", "Price", "Status");

        System.out.println("-------------------------------------------------------------------------------");

        for (int i = 0; i < n; i++) {
            System.out.printf("%-10d %-25s %-20s $%-9.2f %-15s%n",
                    books[i].book_id,
                    books[i].title,
                    books[i].author,
                    books[i].price,
                    books[i].availability_status);
        }

        sc.close();
    }
}