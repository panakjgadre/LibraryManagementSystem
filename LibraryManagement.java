package src;

import java.util.*;

class Book {

    @Override
    public String toString() {
        return "Book [name=" + name + ", author=" + author + ", available=" + available + "]";
    }

    private String name;
    private String author;
    private boolean available;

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

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public Book(String name, String author, boolean available) {
        this.name = name;
        this.author = author;
        this.available = available;
    }
}

class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(String name, String author) {
        Book newBook = new Book(name, author, true);
        books.add(newBook);
        System.out.println("Book added suscessfully");
    }

    public void displayBook() {
        if (books.isEmpty()) {
            System.out.println("no Book available in the library");
        } else {
            System.out.println("Available Books in the library");
            for (Book book : books) {
                System.out.println(book);
            }
        }
    }

    public void getBook(String name) {
        for (Book book : books) {
            if (book.getName().equalsIgnoreCase(name)) {
                if (book.isAvailable()) {
                    book.setAvailable(false);
                    System.out.println("you get the book sucessfully" + name);

                } else {
                    System.out.println("The book is occupied by someone");
                }
                return;
            }

        }
        System.out.println("No Matching book in the Library");
    }

    public void returnBook(String name) {
        for (Book book : books) {
            if (book.getName().equalsIgnoreCase(name)) {
                if (!book.isAvailable()) {
                    book.setAvailable(true);
                    System.out.println("You return this " + name + "Book");

                } else {
                    System.out.println("This book was not Taken ");
                }
                return;
            }
        }
        System.out.println("No " + name + " book available in your ID");
    }

}

public class LibraryManagement {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Library li = new Library();
        boolean exit = false;
        while (!exit) {
            System.out.println("LIBRARY MANAGEMENT SYSTEM");
            System.out.println("1.Add new book");
            System.out.println("2.Display Books");
            System.out.println("3.Get Books");
            System.out.println("4.Return Books");
            System.out.println("5.Exit");
            System.out.println("Enter Choice");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    addBookToLibrary(li);
                    break;
                case 2:
                    li.displayBook();
                    break;
                case 3:
                    getBookFromLibrary(li);
                    break;
                case 4:
                    returnBookToLibrary(li);
                    break;
                case 5:
                    exit = true;

                    System.out.println("Exiting to the library management system");
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }

    private static void addBookToLibrary(Library li) {
        System.out.println("Enter the name of the Book");
        String name = sc.nextLine();
        System.out.println("Enter the Author name of the Book");
        String author = sc.nextLine();
        li.addBook(name, author);
    }

    private static void getBookFromLibrary(Library li) {
        System.out.println("enter the name of the book");
        String name = sc.nextLine();
        li.getBook(name);

    }

    private static void returnBookToLibrary(Library li) {
        System.out.println("Enter the name of the book to return");
        String name = sc.nextLine();
        li.returnBook(name);
    }
}
