// import java.util.*;

// class Book {
//     private String bookname;
//     private String author;
//     private boolean isissued;

//     public Book(String bookname, String author) {
//         this.bookname = bookname;
//         this.author = author;
//         this.isissued = false;

//     }

//     public String getbookname() {
//         return bookname;
//     }

//     public String getauthor() {
//         return author;
//     }

//     public boolean isissued() {
//         return isissued;
//     }

//     public void isissueBook() {
//         isissued = true;
//     }

//     public void returnBook() {
//         isissued = false;
//     }

// }

// class Person {
//     protected String name;

//     public Person(String name) {
//         this.name = name;
//     }

//     public void displayinfo() {
//         System.out.println("Name: " + name);
//     }
// }

// class Admin extends Person {
//     public Admin(String name) {
//         super(name);
//     }

//     public void addBook(List<Book> books, String title, String author) {
//         books.add(new Book(title, author));
//         System.out.println("book added successfully");
//     }

//     public void searchBook(List<Book> books, String title) {
//         for (Book b : books) {
//             if (b.getbookname().equalsIgnoreCase(title)) {
//                 System.out
//                         .println("book found: " + b.getbookname() + "by  " + b.getauthor() + "||issued" + b.isissued());
//                 return;
//             }
//         }
//         System.out.println("book not found");

//     }
// }

// class Member extends Person {
//     public Member(String name) {
//         super(name);
//     }

//     public void issueBook(List<Book> books, String bookname) {
//         for (Book b : books) {
//             if (b.getbookname().equalsIgnoreCase(bookname)) {
//                 if (!b.isissued()) {
//                     b.isissueBook();
//                     System.out.println("book issued sucessfully");
//                     return;
//                 } else {
//                     System.out.println("book is already issued");
//                     return;
//                 }

//             }

//         }
//         System.out.println("book not found");
//     }

//     public void returnBook(List<Book> books, String bookname) {
//         for (Book b : books) {
//             if (b.getbookname().equalsIgnoreCase(bookname)) {
//                 if (b.isissued()) {
//                     b.returnBook();
//                     System.out.println("book returned successfully");
//                     return;

//                 } else {
//                     System.out.println("this book was not issued");
//                     return;
//                 }
//             }
//         }
//         System.out.println("book not found");
//     }
// }

// public class Librarybook {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         List<Book> books = new ArrayList<>();
//         Admin admin = new Admin("Ali");
//         Member member = new Member("Danish");

//         while (true) {
//             System.out.println("**********Library Menu***********");
//             System.out.println("1.Amin- Add Book");
//             System.out.println("2.Amin- SearhbBook");
//             System.out.println("3.Member- Issue Book");
//             System.out.println("4.Member- return Book");
//             System.out.println("Exit");
//             System.out.println("enter your choice: ");
//             int choice =Integer.parseInt(sc.nextLine());
//             sc.nextInt();

//             String bookname, author;

//             switch (choice) {
//                 case 1:
//                     System.out.println("Enter the book name: ");
//                     bookname = sc.nextLine();
//                     System.out.println("Enter the name of  author: ");

//                     author = sc.nextLine();
//                     admin.addBook(books, bookname, author);
//                     break;
//                 case 2:
//                     System.out.println("Enter the book name to search: ");
//                     bookname = sc.nextLine();
//                     admin.searchBook(books, bookname);
//                     break;
//                 case 3:
//                     System.out.println("Enter the book name to issue: ");
//                     bookname = sc.nextLine();
//                     member.issueBook(books, bookname);
//                     break;
//                 case 4:
//                     System.out.println("Enter the book name to return: ");
//                     bookname = sc.nextLine();

//                     member.returnBook(books, bookname);
//                     break;
//                 case 5:
//                     System.out.println("Exiting the system ");
//                     break;
//                 default:
//                     System.out.println(" Invalid choice!!!!! ");
//                     break;
//             }

//         }

//     }

// }
import java.util.*;

// --- Book Class ---
class Book {
    private String title;
    private String author;
    private boolean isIssued;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public void issueBook() {
        isIssued = true;
    }

    public void returnBook() {
        isIssued = false;
    }
}

// --- Person (Parent Class) ---
class Person {
    protected String name;

    public Person(String name) {
        this.name = name;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
    }
}

// --- Admin Class (Inheritance) ---
class Admin extends Person {
    public Admin(String name) {
        super(name);
    }

    public void addBook(List<Book> books, String title, String author) {
        books.add(new Book(title, author));
        System.out.println("Book added successfully.");
    }

    public void searchBook(List<Book> books, String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                System.out.println("Book Found: " + b.getTitle() + " by " + b.getAuthor() + " | Issued: " + b.isIssued());
                return;
            }
        }
        System.out.println("Book not found.");
    }
}

// --- Member Class (Inheritance) ---
class Member extends Person {
    public Member(String name) {
        super(name);
    }

    public void issueBook(List<Book> books, String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                if (!b.isIssued()) {
                    b.issueBook();
                    System.out.println("Book issued successfully.");
                    return;
                } else {
                    System.out.println("Book is already issued.");
                    return;
                }
            }
        }
        System.out.println("Book not found.");
    }

    public void returnBook(List<Book> books, String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                if (b.isIssued()) {
                    b.returnBook();
                    System.out.println("Book returned successfully.");
                    return;
                } else {
                    System.out.println("This book was not issued.");
                    return;
                }
            }
        }
        System.out.println("Book not found.");
    }
}

// --- Main Class ---
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Book> books = new ArrayList<>();
        Admin admin = new Admin("Librarian");
        Member member = new Member("John Doe");

        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Admin - Add Book");
            System.out.println("2. Admin - Search Book");
            System.out.println("3. Member - Issue Book");
            System.out.println("4. Member - Return Book");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            String title, author;
            switch (choice) {
                case 1:
                    System.out.print("Enter Book Title: ");
                    title = sc.nextLine();
                    System.out.print("Enter Book Author: ");
                    author = sc.nextLine();
                    admin.addBook(books, title, author);
                    break;
                case 2:
                    System.out.print("Enter Book Title to Search: ");
                    title = sc.nextLine();
                    admin.searchBook(books, title);
                    break;
                case 3:
                    System.out.print("Enter Book Title to Issue: ");
                    title = sc.nextLine();
                    member.issueBook(books, title);
                    break;
                case 4:
                    System.out.print("Enter Book Title to Return: ");
                    title = sc.nextLine();
                    member.returnBook(books, title);
                    break;
                case 5:
                    System.out.println("Exiting... Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
