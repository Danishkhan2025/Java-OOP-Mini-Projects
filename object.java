
class Employee {
    int id;
    int age;
    String name;
    String department;

    public void printdetails() {
        System.out.println("my id is: " + id);
        System.out.println(" my name is " + name);
        System.out.println(" my department: " + department);
        System.out.println("my age is:" + age);
    }
}

public class object {
    public static void main(String[] args) {
        System.out.println("this is our custom vlaSS");
        Employee danish = new Employee();
        Employee awais = new Employee();
        Employee ahmad = new Employee();
        Employee zayeem = new Employee();

        // Setting artributes
        danish.id = 12;
        danish.name = "Code with danish";
        danish.department = "Software engineering";
        danish.age = 25;
        awais.id = 13;
        awais.age = 33;
        awais.name = "code with awis";
        ahmad.id = 758;
        ahmad.age = 44;
        ahmad.name = "Code with engineering";
        zayeem.name = "Code with zayeem";
        zayeem.id = 44;
        zayeem.department = "Computer science";
        zayeem.age = 20;

        // printing the attributes
        // System.out.println(danish.id);
        // System.out.println(danish.name);
        danish.printdetails();
        awais.printdetails();
        ahmad.printdetails();
        zayeem.printdetails();

    }
}
