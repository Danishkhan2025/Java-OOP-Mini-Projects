
// -------- Book Class --------
class Book {
    // 1. Data members (encapsulation: private)
    private String author;
    private String[] chapterNames;

    // 2. No-argument constructor
    public Book() {
        author = "";
        chapterNames = new String[0]; // empty book
    }

    // 3. Two-argument constructor
    public Book(String a, String[] chapters) {
        author = a;
        chapterNames = chapters;
    }

    // 4. Setters
    public void setAuthor(String a) {
        author = a;
    }

    public void setChapterNames(String[] chapters) {
        chapterNames = chapters;
    }

    // 5. Getters
    public String getAuthor() {
        return author;
    }

    public String[] getChapterNames() {
        return chapterNames;
    }

    // 6. Compare authors of two books
    public boolean compareBooks(Book b) {
        return author.equals(b.author); // true if authors same
    }

    // 7. Compare chapter counts and return book with more
    public Book compareChapterNames(Book b) {
        if (chapterNames.length >= b.chapterNames.length) {
            return this;  // current book
        } else {
            return b;     // other book
        }
    }
}

// -------- Runner Class --------
public class task2 {
    public static void main(String[] args) {
        // 1. First Book using no-argument constructor + setters
        Book b1 = new Book();                 // object made with no-arg constructor
        b1.setAuthor("Fraz");         // set author
        String[] ch1 = {"Ch1", "Ch2", "Ch3"};    // make 3 chapters
        b1.setChapterNames(ch1);              // set chapters

        // 2. Second Book using argument constructor
        String[] ch2 = {"Intro", "Middle", "End", "Extra"}; // 4 chapters
        Book b2 = new Book("George Orwell", ch2);

        // 3. Compare authors
        boolean sameAuthor = b1.compareBooks(b2);
        System.out.println("Same author? " + sameAuthor);

        // 4. Compare chapter counts
        Book bigger = b1.compareChapterNames(b2);
        System.out.println("Book with more chapters is by: " + bigger.getAuthor());
    }
}

