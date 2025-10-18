
class Student {
    // Encapsulated Data Members (private)
    private String name;
    private int[] resultArray = new int[5]; // holds 5 subject marks

    // Argument Constructor
    public Student(String name, int[] resultArray) {
        this.name = name;
        // Copy marks into resultArray
        for (int i = 0; i < 5; i++) {
            this.resultArray[i] = resultArray[i];
        }
    }

    // Method to calculate and return average
    public double average() {
        int sum = 0;
        for (int mark : resultArray) {
            sum += mark;
        }
        return (double) sum / resultArray.length;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for resultArray
    public int[] getResultArray() {
        return resultArray;
    }
}

// Runner class
public class StudentRunner {
    public static void main(String[] args) {
        // Create first student
        int[] marks1 = {85, 90, 78, 88, 92};
        Student s1 = new Student("Ali", marks1);

        // Create second student
        int[] marks2 = {70, 80, 65, 75, 85};
        Student s2 = new Student("Awais", marks2);

        // Calculate averages
        double avg1 = s1.average();
        double avg2 = s2.average();

        System.out.println(s1.getName() + " Average: " + avg1);
        System.out.println(s2.getName() + " Average: " + avg2);

        // Compare averages
        if (avg1 > avg2) {
            System.out.println(s1.getName() + " has higher average.");
        } else if (avg2 > avg1) {
            System.out.println(s2.getName() + " has higher average.");
        } else {
            System.out.println("Both students have the same average.");
        }

        // Create third student (name from s1, resultArray from s2)
        Student s3 = new Student(s1.getName(), s2.getResultArray());
        System.out.println("Third Student: " + s3.getName() + 
                           " Average: " + s3.average());
    }
}

