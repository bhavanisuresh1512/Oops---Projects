import java.util.*;

class Book {

    int id;
    String title;
    String author;
    boolean issued;

    void setBook(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    void issueBook() {
        issued = true;
    }

    void displayBook() {
        System.out.println("Book ID   : " + id);
        System.out.println("Title     : " + title);
        System.out.println("Author    : " + author);
        System.out.println("Issued    : " + (issued ? "Yes" : "No"));
        System.out.println("---------------------------");
    }
}

public class LibraryApp {   // 👈 matches file name

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of books: ");
        int n = sc.nextInt();
        sc.nextLine();

        Book[] books = new Book[n];

        for (int i = 0; i < n; i++) {
            books[i] = new Book();

            System.out.println("\nEnter details for Book " + (i + 1));

            System.out.print("Enter Book ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Title: ");
            String title = sc.nextLine();

            System.out.print("Enter Author: ");
            String author = sc.nextLine();

            books[i].setBook(id, title, author);
        }

        // Issue first book (example)
        if (n > 0) {
            books[0].issueBook();
        }

        System.out.println("\n--- Library Books ---");
        for (int i = 0; i < n; i++) {
            books[i].displayBook();
        }

        sc.close();
    }
}