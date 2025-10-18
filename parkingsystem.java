import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.InputMismatchException;
import java.util.Scanner;

public class parkingsystem {
    static final String FILE_NAME = "park-data.txt";
    static final String USER_NAME = "danish";
    static final String PASS_WORD = "12345";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        if (adminLogin()) {

            int choice;

            do {
                System.out.println("============PARKING SYSTEM MENU================");
                System.out.println("1.Park a car");
                System.out.println("2.Remove a car");
                System.out.println("3.View Parked cars");
                System.out.println("4.Search car by number");
                System.out.println("5.Exit");
                System.out.println("Enter your choice ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        parkcar();
                        break;
                    case 2:
                        removecar();
                        break;
                    case 3:
                        viewcar();

                        break;
                    case 4:
                        searchcar();
                        break;
                    case 5:
                        System.out.println("Exiting the System...Thank you!!!!");
                        break;
                        
                    default:
                        System.out.println("Invalid choice. Enter the Valid choice");

                }
            } while (choice != 5);

        } else {
            System.out.println("Access denied...");
        }
    }

    public static boolean adminLogin() {
        System.out.println("****Admin Login*************");
        System.out.println("Enter user name: ");
        String name = sc.nextLine();
        System.out.println("Enter the password: ");
        String Password = sc.nextLine();
        return name.equals(USER_NAME) &&
                Password.equals(PASS_WORD);

    }

    public static void parkcar() {

        System.out.println("Enter the number of car: ");
        String num = sc.nextLine();
        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);
            fw.write(num + "\n" );
            fw.close();
            System.out.println("Car parked successfully");

        } catch (Exception e) {
            System.out.println("Error during writing the file'");
        }
    }

    public static void removecar() {
        viewcar();
        System.out.println("enter the number of slot  to remove car: ");
        int slot = sc.nextInt();
        sc.nextLine();

        try {

            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String lines[] = new String[1000];
            int count = 0;
            String Line;
            while ((Line = br.readLine()) != null) {
                lines[count] = Line;
                count++;

            }
            br.close();
            if (slot >= 1 && slot <= count) {
                lines[slot - 1] = Line;

                FileWriter fw = new FileWriter(FILE_NAME);
                for (int i = 0; i < count; i++) {
                    fw.write(lines[i] + "\n");
                }
                fw.close();
                System.out.println("car removed from slot  " + slot);
            } else {
                System.out.println("enter the invalid slot number");
            }

        } catch (InputMismatchException  e) {
            System.out.println(" plz  enter only slot number ");
        }catch(Exception e){
            System.out.println(" error during deletiong the file");
            
            
        }
         
    }

    public static void viewcar() {
        System.out.println("********current parking slots**********");
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String Line;
            int slot = 1;
            while ((Line = br.readLine()) != null) {
                System.out.println("slot" + slot + ": " + Line);
                slot++;
            }
            br.close();

        } catch (Exception e) {
            System.out.println(" No more car parked");
            // TODO: handle exception
        }
    }

    public static void searchcar() {
        System.out.println("enter the car to search");
        String search = sc.nextLine();
        boolean found = false;
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line ;
            int slot=1;
            while ((line = br.readLine()) != null) {
                if (line.trim().toLowerCase().equals(search)) {
                    System.out.println("Car found  " + line + " at slot "+ slot );
                    found = true;
                    break;
                    
                }
                slot++;

            }
            br.close();
            if (!found) {
                System.out.println("this car is not found in the list");

            }
        } catch (Exception e) {
            System.out.println("error during reading the file");
        }

    }

}
