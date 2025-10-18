import java.util.Scanner;

class Product {
    int id;
    String name;
    double price;
    int quantity;

    Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;

    }

    public void DisplayProduct() {
        System.out.println("Product Id: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Producty Price: " + price);
        System.out.println("Product Quantity: " + quantity);

    }

    void upadateQuantity(int soldQuantity) {
        if (soldQuantity <= quantity) {
            quantity -= soldQuantity;
            System.out.println(soldQuantity + "unit sold Sucessfully!");
        } else {
            System.out.println("Insufficient quantity!");
        }

    }
}

public class objectarray1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product[] product = new Product[3];
        product[0] = new Product(101, "Laptop", 50000, 10);
        product[1] = new Product(102, "tab", 4000, 30);
        product[2] = new Product(103, "Lamp", 40000, 40);
        int choice;
        do {
            System.out.println("====Inventery Management System===");
            System.out.println("1.View All Products");
            System.out.println("2.Search Product by Id");
            System.out.println("3.Sell Product");
            System.out.println("4.Exit");
            System.out.println("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Available Products");
                    for (Product p : product) {
                        System.out.println("---------------------------");
                        p.DisplayProduct();

                    }
                    break;
                case 2:
                    System.out.println("Enter the product Id: ");
                    int Searchid = sc.nextInt();
                    boolean found = false;
                    for (Product p : product) {
                        if (p.id == Searchid) {
                            p.DisplayProduct();
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("product not found!!");

                    }

                case 3:
                    System.out.println("Enter the productID to sell");
                    int sellid = sc.nextInt();
                    boolean update = false;
                    for (Product p : product) {
                        if (p.id == sellid) {
                            System.out.println("Enter the  quantuty to sell: ");
                            int quantity = sc.nextInt();
                            p.upadateQuantity(quantity);
                            update = true;

                        }

                    }
                    if (!update) {
                        System.out.println("Product not found!");

                    }
                    break;
                case 4:
                    System.out.println("Exiting the system ...Thank you!!");
                    break;

                default:
                    System.out.println("Invalid choice!plz try again.");
                    break;
            }

        } while (choice != 4);

    }

}
