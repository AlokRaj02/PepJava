package librarymanagement;

public class LibraryBook extends BookItem {

    private boolean isAvailable = true;
    private String issuedTo = "None";
    private String description;

    public LibraryBook(String title, int bookId, String author) {
        super(title, bookId, author);
        this.description = "No description provided.";
    }

    public LibraryBook(String title, int bookId, String author, String description) {
        super(title, bookId, author);
        this.description = description;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getIssuedTo() {
        return issuedTo;
    }

    @Override
    public void displayBookDetails() {
        System.out.println("Title: " + title);
        System.out.println("Book ID: " + bookId);
        System.out.println("Author: " + author);
        System.out.println("Description: " + description);
        System.out.println("Available: " + isAvailable);
        System.out.println("Issued To: " + issuedTo);
    }

    public void issueBook() {
        if (isAvailable) {
            isAvailable = false;
            issuedTo = "Unknown";
            System.out.println("Book issued successfully.");
        } else {
            System.out.println("Book already issued.");
        }
    }

    public void issueBook(String studentName) {
        if (isAvailable) {
            isAvailable = false;
            issuedTo = studentName;
            System.out.println("Book issued to " + studentName);
        } else {
            System.out.println("Book already issued.");
        }
    }

    public void issueBook(String studentName, int issueDurationDays) {
        if (isAvailable) {
            isAvailable = false;
            issuedTo = studentName;

            System.out.println("Book issued to " + studentName);

            if (issueDurationDays > MAX_ISSUE_DAYS) {
                System.out.println("Warning: Issue duration exceeds MAX_ISSUE_DAYS.");
            }

        } else {
            System.out.println("Book already issued.");
        }
    }

    public void returnBook() {
        isAvailable = true;
        issuedTo = "None";
        System.out.println("Book returned successfully.");
    }

    @Override
    public String toString() {
        return "LibraryBook [title=" + title +
                ", bookId=" + bookId +
                ", author=" + author +
                ", available=" + isAvailable + "]";
    }
}