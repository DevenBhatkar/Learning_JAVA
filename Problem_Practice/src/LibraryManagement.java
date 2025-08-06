import java.util.Scanner;

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Show library info
        Library.showLibraryInfo();
        System.out.println("Welcome to the Library\n");

        // Get Member details
        System.out.print("Enter Member ID: ");
        int memberId = sc.nextInt();
        System.out.print("Enter Name: ");
        String name = sc.next();
        System.out.print("Enter Email: ");
        String email = sc.next();

        Member member = new Member();
        member.setMemberDetails(memberId, name, email);

        // Get Book details
        System.out.print("Enter Book ID: ");
        int bookId = sc.nextInt();
        System.out.print("Enter Title: ");
        String title = sc.next();
        System.out.print("Enter Author: ");
        String author = sc.next();
        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        Book book = new Book(bookId, title, author, price);

        // Issue book
        Library lib = new Library();
        System.out.println("\nIssuing Book...\n");
        lib.issueBook(member, book);
    }
}

// =================== Book Class ===================

class Book {
    int bookId;
    String title;
    String author;
    double price;

    public Book() {
        this.bookId = 0;
        this.title = "Unknown";
        this.author = "Unknown";
        this.price = 0.0;
    }

    public Book(String title, double price) {
        this.title = title;
        this.price = price;
    }

    public Book(int bookId, String title, String author, double price) {
        this(title, price);
        this.bookId = bookId;
        this.author = author;
    }

    public void displayDetails() {
        System.out.println("Book Details:");
        System.out.println("Book ID: " + this.bookId);
        System.out.println("Title: " + this.title);
        System.out.println("Author: " + this.author);
        System.out.println("Price: " + this.price);
    }
}

// =================== Member Class ===================

class Member {
    int memberId;
    String name;
    String email;

    public void setMemberDetails(int memberId, String name, String email) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
    }

    public void viewProfile() {
        System.out.println("\nMember Profile:");
        System.out.println("Member ID: " + this.memberId);
        System.out.println("Name: " + this.name);
        System.out.println("Email: " + this.email);
    }
}

// =================== Library Class ===================

class Library {
    static String libraryName = "City Central Library";

    static void showLibraryInfo() {
        System.out.println("Library Name: " + libraryName);
    }

    public void issueBook(Member m, Book b) {
        System.out.println("Book \"" + b.title + "\" issued to " + m.name);
        b.displayDetails();
        m.viewProfile();
    }
}
