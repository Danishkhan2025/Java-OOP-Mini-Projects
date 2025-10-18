
// Define a class named Patient
class Patient {
    // Attributes (instance variables) of the Patient class
    String Id;       // Stores Patient ID
    String name;     // Stores Patient Name
    int age;         // Stores Patient Age
    String disease;  // Stores Patient Disease
    String contact;  // Stores Patient Contact Number

    // Constructor to initialize Patient object
    Patient(String i, String n, int a, String d, String c) {
        // "this" is not used here because variable names are different
        Id = i;         // Assign passed parameter i to Id
        name = n;       // Assign passed parameter n to name
        age = a;        // Assign passed parameter a to age
        disease = d;    // Assign passed parameter d to disease
        contact = c;    // Assign passed parameter c to contact
    }

    // Method to display patient details
    public void Display() {
        // Printing patient details using System.out.println
        System.out.println(
            "Patient Id: " + Id + "\n" +             // Print ID
            "Patient Name: " + name + "\n" +         // Print Name
            "Patient Age: " + age + "\n" +           // Print Age
            "Patient Disease: " + disease + "\n" +   // Print Disease
            "Contact No: " + contact                 // Print Contact
        );
    }
}

// Main class to run the program
public class Assignment1 {
    public static void main(String[] args) {
        // Create an object p1 of Patient class and pass values to constructor
        Patient p1 = new Patient("p101", "Awais", 19, "Fever", "0300123344");

        // Call Display method to show patient details
        p1.Display();
    }
}
