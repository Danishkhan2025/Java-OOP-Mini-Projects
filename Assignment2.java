// Doctor class 
class Doctor {
    private int doctorID;
    private String name;
    private String specialization;
    private double fee;

    // Constructor 1: Only doctorID and name
    Doctor(int doc, String n) {
        doctorID = doc;
        name = n;

    }

    // Constructor 2: doctorID, name, specialization
    Doctor(int doc, String n, String spec) {
        doctorID = doc;
        name = n;
        specialization = spec;

    }

    // Constructor 3: doctorID, name, specialization, fee
    Doctor(int doc, String na, String spec, double fe) {
        doctorID = doc;
        name = na;
        specialization = spec;
        fee = fe;
    }

    // Display method
    public void displayInfo() {
        System.out.println("Doctor ID: " + doctorID);
        System.out.println("Name: " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("Fee: " + fee);
        System.out.println("---------------------------");
    }

    // Main method to test constructors
}
    public class A {

        public static void main(String[] args) {
            // Using constructor 1
            Doctor d1 = new Doctor(101, "Dr. Ali");

            // Using constructor 2
            Doctor d2 = new Doctor(102, "Dr. Ayesha", "Cardiologist");

            // Using constructor 3
            Doctor d3 = new Doctor(103, "Dr. Ahmed", "Dentist", 1500.0);

            // Display info of doctors
            d1.displayInfo();
            d2.displayInfo();
            d3.displayInfo();
        }
    }
