import java.util.ArrayList;
import java.util.Scanner;

class student {
   private int id;
   private String name;
   private String department;
   private double cgpa;

   student() {
      this.id = 0;
      this.name = "   assigned";
      this.department = "undeclared";
      this.cgpa = 0.00;
   }

   student(int id, String name, String department, double cgpa) {
      this.id = id;
      this.name = name;
      this.department = department;
      this.cgpa = cgpa;
   }

   public int getid() {
      return id;

   }

   public String getname() {
      return name;

   }

   public String getdepartment() {
      return department;

   }

   public double getcgpa() {
      return cgpa;
   }

   public void setname(String name) {
      this.name = name;

   }

   public void setDepartment(String department) {
      this.department = department;

   }

   public void setCgpa(double cgpa) {
      this.cgpa = cgpa;
   }

   public void displaystudent() {
      System.out.println("ID: " + id);
      System.out.println("Name: " + name);
      System.out.println("Department: " + department);
      System.out.println("Cgpa: " + cgpa);
   }

}

public class Studentsystem {
   private static ArrayList<student> students = new ArrayList<>();
   private static Scanner sc = new Scanner(System.in);

   public static void main(String[] args) {
      int choice;
      do {
         System.out.println("1.Add new student");
         System.out.println("2.Display all Students");
         System.out.println("3.Search student by ID");
         System.out.println("4.Update student info");
         System.out.println("5.Exit");
         System.out.println("Enetr your choice: ");
         choice = sc.nextInt();
         switch (choice) {
            case 1:
               addstudent();
               break;
            case 2:
               displayAll();
               break;
            case 3:
               searchstudent();
               break;
            case 4:
               updateStudent();
               break;
            case 5:
               System.out.println("Exit");
               break;
            default:
               System.out.println("invalid choice");

         }

      } while (choice != 5);

   }

   public static void addstudent() {
      System.out.println("Enter ID: ");
      int id = sc.nextInt();
      sc.nextLine();
      System.out.println("Enter Name: ");
      String name =sc.nextLine();
      
      System.out.println("Enter Department: ");
      String department = sc.nextLine();
      System.out.println("Enter CGPA: ");
      double cgpa = sc.nextDouble();

      student s = new student(id, name,  department, cgpa);
      students.add(s);
      System.out.println("Student added Sucessfully");

   }

   public static void displayAll() {
      if (students.isEmpty()) {
         System.out.println("no students to show ");
      }
      for (student s : students) {
         System.out.println("\n.............................");
         s.displaystudent();

      }
   }
   public static void searchstudent() {
      System.out.println("Enter ID: ");
      int id = sc.nextInt();
      for (student s : students) {

         if (s.getid() == id) {
            System.out.println("Student found");
            s.displaystudent();
            return;
         }
      }
      System.out.println("student not found");
   }

   public static void updateStudent() {
      System.out.print("Enter ID to update: ");
      int id = sc.nextInt();
      for (student s : students) {
         if (s.getid() == id) {
            sc.nextLine();
            System.out.print("Enter new name: ");
            String name = sc.nextLine();
            System.out.print("Enter new department: ");
            String dept = sc.nextLine();
            System.out.print("Enter new CGPA: ");
            double cgpa = sc.nextDouble();
            s.setname(name);
            s.setDepartment(dept);
            s.setCgpa(cgpa);
            System.out.println("Student info updated.");
            return;
         }
      }
      System.out.println("Student not found.");
   }

}
