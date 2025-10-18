import java.util.ArrayList;

class Person {
    private String name;
    private int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;

    }

    public String getname() {
        return name;
    }

    public int getage() {
        return age;
    }

    public void displayPerson() {
        System.out.println("Name : " + name);
        System.out.println("Age: " + age);
    }
}

class Doctor extends Person {
    private String specilization;

    Doctor(String name, int age, String specilization) {

        super(name, age);
        this.specilization = specilization;

    }

    public String getSpecilization() {
        return specilization;
    }

    public void displayDoctor() {
        System.out.println("Doctor name: " + getname());
        System.out.println("Doctor age: " + getage());
        System.out.println("Specilization: " + specilization);
    }

}

class Patient extends Person {
    private String disease;

    Patient(String name, int age, String disease) {
        super(name, age);
        this.disease = disease;

    }

    public String getdisease() {
        return disease;
    }

    public void displayPatient() {
        System.out.println("Patient Name: " + getname());
        System.out.println("Age: " + getage());
        System.out.println("Disease: " + getdisease());
    }
}

class Hospital {
    private String hospitalName;
    private ArrayList<Doctor> doctors;
    private ArrayList<Patient> patients;

    Hospital(String hospitalName) {
        this.hospitalName = hospitalName;
        doctors = new ArrayList<>();
        patients = new ArrayList<>();
    }

    public void addDoctor(Doctor d) {
        doctors.add(d);
    }

    public void addPatient(Patient p) {
        patients.add(p);
    }

    public void showDoctors() {
        System.out.println("===Doctor List===");
        for (Doctor d : doctors) {
            System.out.println("***************");

            d.displayDoctor();

        }
    }

    public void showPatients() {
        System.out.println("===Patients List===");
        for (Patient p : patients) {
            System.out.println("****************");

            p.displayPerson();

        }
    }

    public void AssignDoctortoPatient(Doctor d, Patient p) {
        System.out.println("===Doctor  Assigning List ====");

        System.out.println(" Assigning " + d.getname() + "  to patient " + p.getname());

        System.out.println(
                " Ok " + p.getname() + " will be treated by " + d.getname() + d.getSpecilization() + " Specialist ");
    }

}

public class task4 {
    public static void main(String[] args) {
        Hospital h = new Hospital("City Care Hospitals ");

        Doctor d1 = new Doctor("Dr.Ahmad", 49, "Cardiology");
        Doctor d2 = new Doctor("Ali", 43, "Neurology");

        Patient p1 = new Patient("Uzair", 20, "Fever");
        Patient p2 = new Patient("Hina", 30, "Migraine");

        h.addDoctor(d1);
        h.addDoctor(d2);
        h.addPatient(p2);
        h.addPatient(p1);

        h.showDoctors();
        h.showPatients();

        h.AssignDoctortoPatient(d1, p1);

        h.AssignDoctortoPatient(d2, p2);

    }

}
