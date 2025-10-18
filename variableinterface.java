// interface customerDani {
//      int amt =9; 
// // variables are public because we are using outside the interface 
// //  final +static +  public =variables
//     void purchase();       //public +abstact 
//     // public abstract void purchase();  same as above
//     // if method is not public we cannot  implements outside interface    
// }
// class sellerfasi implements customerDani{
//     @Override
//     public void purchase(){
//     //   amt=7; final
//         System.out.println("fasi needs "+ amt +" kg rice" );
//     }    
// }
// class check{
//     public static void main(String[] args) {
//         customerDani c=new sellerfasi();
//         c.purchase();   
//         System.out.println(customerDani.amt);   //  variables are static
//         // customerDani can go another seller also
//         // doest not depend on object
//         // can be call by direcrt interface
//     }
// }

// E-commerce Product Catalog with Admin & Customer Login (Console-Based)
import java.util.*;

// Base class User - Represents a general user with login capability
// This class holds common properties (email, password, name) and login method for both Admin & Customer
class User {
    protected String email;
    protected String password;
    protected String name;

    // Constructor to initialize user details (email, password, name)
    // Constructor is used to initialize object state when an object is created
    public User(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }

    // Method to verify login credentials. Returns true if email and password match.
    // Benefit: Encapsulates login logic inside User class, reusable for Admin & Customer
    public boolean login(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }
}

// Admin class inherits from User and has additional admin functionalities
// Benefit of Inheritance: Reuse User's properties and methods (DRY Principle)
class Admin extends User {
    public Admin(String email, String password, String name) {
        super(email, password, name); // Calling Parent Constructor
    }

    // Admin Dashboard: Looping Menu to handle Admin-specific operations
    public void adminDashboard(ProductCatalog catalog, Scanner sc) // 'catalog' is passed to access product-related methods, 'sc' is passed for user inputs without re-creating Scanner {
        int choice;
        do { // Loop used for continuous dashboard interaction until logout
            System.out.println("\n--- Admin Dashboard ---");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Delete Product");
            System.out.println("4. View All Products");
            System.out.println("5. Logout");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            // Based on admin's choice, call corresponding method from ProductCatalog
            switch (choice) {
                case 1:
                    catalog.addProduct(sc);
                    break;
                case 2:
                    catalog.updateProduct(sc);
                    break;
                case 3:
                    catalog.deleteProduct(sc);
                    break;
                case 4:
                    catalog.displayProducts();
                    break;
                case 5:
                    System.out.println("Logging out...");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 5); // Iteration: loop repeats until admin selects logout
    }
}

// Customer class inherits from User and has functionalities to browse and search products
class Customer extends User {
    public Customer(String email, String password, String name) {
        super(email, password, name); // Reusing User's Constructor
    }

    // Customer Dashboard with options to view and search products
    public void customerDashboard(ProductCatalog catalog, Scanner sc) // 'catalog' allows accessing product list, 'sc' handles input, avoids multiple Scanner objects {
        int choice;
        do { // Loop for continuous customer interactions
            System.out.println("\n--- Customer Dashboard ---");
            System.out.println("1. Browse Products");
            System.out.println("2. Search Product");
            System.out.println("3. Logout");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            // Switch to execute functionality based on choice
            switch (choice) {
                case 1:
                    catalog.displayProducts();
                    break;
                case 2:
                    System.out.print("Enter Product Name to Search: ");
                    String name = sc.nextLine();
                    catalog.searchProduct(name);
                    break;
                case 3:
                    System.out.println("Logging out...");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 3); // Loop until logout
    }
}

// Product class represents product entity with attributes and methods
class Product {
    private static int idCounter = 1; // Static variable ensures unique Product IDs
    private int productId;
    private String productName;
    private String category;
    private double price;
    private int stock;

    // Constructor initializes product details and assigns unique ID
    // Benefit: Whenever a new product object is created, its data is initialized immediately
    public Product(String productName, String category, double price, int stock) {
        this.productId = idCounter++; // Unique ID auto-increment
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    // Getters: Accessing private data
    public int getProductId() { return productId; }
    public String getProductName() { return productName; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    // Setters: Updating data when required
    public void setProductName(String productName) { this.productName = productName; }
    public void setCategory(String category) { this.category = category; }
    public void setPrice(double price) { this.price = price; }
    public void setStock(int stock) { this.stock = stock; }

    // Display method to show product info in a structured format
    public void displayProduct() {
        System.out.println("ID: " + productId + ", Name: " + productName + ", Category: " + category + ", Price: $" + price + ", Stock: " + stock);
    }
}

// ProductCatalog manages product collection & CRUD operations (Add, Update, Delete, Display, Search)
class ProductCatalog {
    private List<Product> products = new ArrayList<>(); // List used to store dynamic products

    // Adds a new product by taking user input
    public void addProduct(Scanner sc) {
        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Category: ");
        String category = sc.nextLine();
        System.out.print("Enter Price: ");
        double price = sc.nextDouble();
        System.out.print("Enter Stock Quantity: ");
        int stock = sc.nextInt();
        sc.nextLine(); // consume newline

        products.add(new Product(name, category, price, stock)); // Object Creation & Addition
        System.out.println("Product Added Successfully!");
    }

    // Updates an existing product by ID using iteration to locate product
    public void updateProduct(Scanner sc) {
        System.out.print("Enter Product ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Product p : products) { // Iteration over product list
            if (p.getProductId() == id) {
                System.out.print("Enter New Name: ");
                p.setProductName(sc.nextLine());
                System.out.print("Enter New Category: ");
                p.setCategory(sc.nextLine());
                System.out.print("Enter New Price: ");
                p.setPrice(sc.nextDouble());
                System.out.print("Enter New Stock: ");
                p.setStock(sc.nextInt());
                sc.nextLine();
                System.out.println("Product Updated Successfully!");
                return;
            }
        }
        System.out.println("Product ID Not Found!"); // If ID not matched
    }

    // Deletes a product using Iterator to safely remove items while looping
    public void deleteProduct(Scanner sc) {
        System.out.print("Enter Product ID to Delete: ");
        int id = sc.nextInt();
        sc.nextLine();
        Iterator<Product> it = products.iterator();
        while (it.hasNext()) {
            Product p = it.next();
            if (p.getProductId() == id) {
                it.remove(); // Safe removal during iteration
                System.out.println("Product Deleted Successfully!");
                return;
            }
        }
        System.out.println("Product ID Not Found!");
    }

    // Display all products
    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("No Products Available.");
            return;
        }
        System.out.println("\n--- Product List ---");
        for (Product p : products) { // Iteration to print each product
            p.displayProduct();
        }
    }

    // Search for products by name (partial matching using contains)
    public void searchProduct(String name) {
        boolean found = false;
        for (Product p : products) {
            if (p.getProductName().toLowerCase().contains(name.toLowerCase())) {
                p.displayProduct();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Product Not Found.");
        }
    }
}

// Main class where program execution starts
public class EcommerceProductCatalogS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductCatalog catalog = new ProductCatalog(); // Created once and passed to Admin/Customer for centralized product management

        // Creating Admin & Customer objects using Constructor Initialization
        Admin admin = new Admin("admin@example.com", "admin123", "Admin User");
        Customer customer = new Customer("customer@example.com", "cust123", "Customer User");

        // Main program loop for selecting login type
        while (true) {
            System.out.println("\n--- E-commerce Product Catalog ---");
            System.out.println("1. Admin Login");
            System.out.println("2. Customer Login");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                // Admin Login Flow
                System.out.print("Enter Admin Email: ");
                String email = sc.nextLine();
                System.out.print("Enter Password: ");
                String password = sc.nextLine();

                if (admin.login(email, password)) {
                    System.out.println("\nWelcome, " + admin.name);
                    admin.adminDashboard(catalog, sc);
                } else {
                    System.out.println("Invalid Admin Credentials!");
                }
            } else if (choice == 2) {
                // Customer Login Flow
                System.out.print("Enter Customer Email: ");
                String email = sc.nextLine();
                System.out.print("Enter Password: ");
                String password = sc.nextLine();

                if (customer.login(email, password)) {
                    System.out.println("\nWelcome, " + customer.name);
                    customer.customerDashboard(catalog, sc);
                } else {
                    System.out.println("Invalid Customer Credentials!");
                }
            } else if (choice == 3) {
                // Exit Program
                System.out.println("Exiting... Goodbye!");
                break;
            } else {
                System.out.println("Invalid Choice!");
            }
        }

        sc.close(); // Scanner Close
    }
}
