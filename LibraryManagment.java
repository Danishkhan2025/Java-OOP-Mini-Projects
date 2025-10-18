class Library {
    private int BookId;
    private String BookTitle;
    private String Author;
    public String LibraryName;

    Library() {
        this.BookId = 0;
        this.BookTitle = "Unknown";
        this.Author = "Unknown";

    }

    Library(int BookId) {
        this.BookId = BookId;
        this.BookTitle = "Unknown";
        this.Author = "Unknown";
    }

    Library(int BookId, String BookTitle, String Author) {
        this.BookId = BookId;
        this.BookTitle = BookTitle;
        this.Author = Author;

    }

    public void setBookDetails(int BookId, String BookTitle, String Author) {
        this.BookId = BookId;
        this.BookTitle = BookTitle;
        this.Author = Author;

    }

    public int getBookId() {
        return BookId;
    }

    public String getBookTitle() {
        return BookTitle;
    }

    public String getAuthor() {
        return Author;
    }

    public void Display() {
        System.out.println("Library Name: " + LibraryName);
        System.out.println("Book ID: " + BookId);
        System.out.println("Book Title: " + BookTitle);
        System.out.println("Book Author: " + Author);
        System.out.println("******************************************");

    }

}

public class LibraryManagment {
    public static void main(String[] args) {
        Library b = new Library();
        b.LibraryName = "Central Library";
        b.Display();

        Library b1 = new Library(001, "Java Programming", "Danish");
        b1.LibraryName = "Central  Library";
        b1.Display();
        Library b2 = new Library(002, "Python", "Alex");
        b2.LibraryName = "City Library";
        b2.Display();
    }

}
