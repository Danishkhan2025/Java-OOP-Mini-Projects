// File: StudentArray.java
class Student {
    String name;
    int rollNumber;
    public String getRollNumber;

    void display() {
        System.out.println("Name: " + name + ", Roll No: " + rollNumber);
    }

    public void setName(String string) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setName'");
    }

    public void setRollnumber(int i) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setRollnumber'");
    }

    public String getName() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getName'");
    }
}

public class StudentArray {
    public static void main(String[] args) {
        Student[] students = new Student[3];

        // Initialize objects
        students[0] = new Student();
        students[0].name = "Ali";
        students[0].rollNumber = 1;

        students[1] = new Student();
        students[1].name = "Ahmed";
        students[1].rollNumber = 2;

        students[2] = new Student();
        students[2].name = "Sara";
        students[2].rollNumber = 3;

        // Display all students
        for (Student s : students) {
            s.display();
        }
    }
}

