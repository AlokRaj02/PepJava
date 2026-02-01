package librarymanagement;

import java.util.ArrayList;

public class LibraryUtility {

    public static int countTotalBooks(ArrayList<LibraryBook> books) {
        return books.size();
    }

    public static void displaySystemMessage() {
        System.out.println("Welcome to Library Management System");
    }

    public static void main(String[] args) {

        displaySystemMessage();

        LibraryBook book1 = new LibraryBook("Java Basics", 101, "James Gosling");

        LibraryBook book2 = new LibraryBook(
                "OOP Concepts",
                102,
                "Bjarne Stroustrup",
                "Advanced OOP"
        );

        ReferenceBook refBook = new ReferenceBook(
                "Encyclopedia",
                201,
                "Oxford"
        );

        book1.issueBook("Alok");
        book1.issueBook("Alok", 10);
        book1.returnBook();

        refBook.issueBook();

        book1.displayBookDetails();
        System.out.println();

        refBook.displayBookDetails();
        System.out.println();

        ArrayList<LibraryBook> books = new ArrayList<>();

        books.add(book1);
        books.add(book2);

        System.out.println("Total books: " + countTotalBooks(books));
    }
}