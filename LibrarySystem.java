
interface Borrowable {
    void borrowBook();
    void returnBook();
}
// Abstract class Person
abstract class Person {
    protected String name;
    protected int id;

    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public abstract void showDetails();
}

// Student member class
class StudentMember extends Person implements Borrowable {
    private String department;
    private int borrowedBooks;

    public StudentMember(String name, int id, String department) {
        super(name, id);
        this.department = department;
        this.borrowedBooks = 0;
    }

    @Override
    public void showDetails() {
        System.out.println("Student: " + name + " | ID: " + id + " | Dept: " + department + " | Books borrowed: " + borrowedBooks);
    }

    @Override
    public void borrowBook() {
        if (borrowedBooks < 3) {
            borrowedBooks++;
            System.out.println(name + " borrowed a book. Total now: " + borrowedBooks);
        } else {
            System.out.println(name + " cannot borrow more than 3 books.");
        }
    }

    @Override
    public void returnBook() {
        if (borrowedBooks > 0) {
            borrowedBooks--;
            System.out.println(name + " returned a book. Remaining: " + borrowedBooks);
        } else {
            System.out.println(name + " has no books to return.");
        }
    }
}

// Teacher member class
class TeacherMember extends Person implements Borrowable {
    private String subject;
    private int borrowedBooks;

    public TeacherMember(String name, int id, String subject) {
        super(name, id);
        this.subject = subject;
        this.borrowedBooks = 0;
    }

    @Override
    public void showDetails() {
        System.out.println("Teacher: " + name + " | ID: " + id + " | Subject: " + subject + " | Books borrowed: " + borrowedBooks);
    }

    @Override
    public void borrowBook() {
        if (borrowedBooks < 5) {
            borrowedBooks++;
            System.out.println(name + " borrowed a book. Total now: " + borrowedBooks);
        } else {
            System.out.println(name + " cannot borrow more than 5 books.");
        }
    }

    @Override
    public void returnBook() {
        if (borrowedBooks > 0) {
            borrowedBooks--;
            System.out.println(name + " returned a book. Remaining: " + borrowedBooks);
        } else {
            System.out.println(name + " has no books to return.");
        }
    }
}

// Book class with encapsulation
class Book {
    private String title;
    private String author;
    private String ISBN;

    public Book(String title, String author, String ISBN) {
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
    }

    public void showBookInfo() {
        System.out.println("Book: " + title + " | Author: " + author + " | ISBN: " + ISBN);
    }
}

// Main class
public class LibrarySystem {
    public static void main(String[] args) {
        // Creating books
        Book b1 = new Book("Java Programming", "James Gosling", "J123");
        Book b2 = new Book("OOP Concepts", "Grady Booch", "O456");

        // Display books
        b1.showBookInfo();
        b2.showBookInfo();

        System.out.println();

    
        StudentMember student = new StudentMember("Ali", 101, "Computer Science");
        TeacherMember teacher = new TeacherMember("Dr. Khan", 201, "Software Engineering");

        Person p1 = student;
        Person p2 = teacher;

        p1.showDetails();
        p2.showDetails();

        System.out.println();

        // Interface usage
        Borrowable s = student;
        Borrowable t = teacher;

        s.borrowBook(); s.borrowBook(); s.borrowBook(); s.borrowBook(); 
        t.borrowBook(); t.borrowBook();

        System.out.println();

        s.returnBook();
        t.returnBook();

        System.out.println();
        p1.showDetails();
        p2.showDetails();
    }
}

