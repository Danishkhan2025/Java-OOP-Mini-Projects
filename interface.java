import java.util.Scanner;
interface client {
    void input();
    void output();
}
class danish implements client {
    String name;
    int salary;
    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the user name: ");
        name = sc.nextLine();
        System.out.println("enter the salary");
        salary = sc.nextInt();
    }
    public void output() {
        System.out.println(name + " " + salary);
    }    
    public static void main(String[] args) {
        client c = new danish();
        c.input();
        c.output();
    }
}
