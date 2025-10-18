
// class DefaultConstructorExample {
//     int x;

//     // No constructor defined → Java provides a default one

//     void display() {
//         System.out.println("x = " + x);
//     }

//     public static void main(String[] args) {
//         DefaultConstructorExample obj = new DefaultConstructorExample();
//         obj.display();  // x = 0 (default value)
//     }
// }

// Create a class Book with title and price variables. Do not define any constructor. Create an object and print the values.
// class Book {
//     String title;
//     int price;

//     void display() {
//         System.out.println("Book title: " + title);
//         System.out.println("Book price: " + price);
//     }

//     public static void main(String[] args) {
//         Book b1 = new Book();
//         b1.display();
//     }

// }

// Create a class Employee with id and salary fields. Do not write a constructor. Create 2 objects and print their default values.
class Employee {
    String name;
    int id;
    double salary;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("id" + id);
        System.out.println("salary " + salary);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.display();
    }
}