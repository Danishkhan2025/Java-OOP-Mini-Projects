interface payable {
    void payamount();
}
abstract class person {
    protected String name;
    protected int id;

    public person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public abstract void showdetails();
}

class student extends person implements payable {
    private String course;
    private double fee;

    public student(String name, int id, String course, int fee) {
        super(name, id);

        this.course = course;
        this.fee = fee;
    }

    @Override
    public void payamount() {

        System.out.println(name + "paid fee" + fee);
    }

    @Override
    public void showdetails() {

        System.out.println(
       "Student: " + name + "\n" + " ID: " + id + "\n" + " Course: " + course + "\n" + " fee: " + fee);
    }

    public double setfee() {
        return fee;
    }

    public void getfee() {
        this.fee = fee;
    }

}
class teacher extends person implements payable{
    private String subject; 
    private double salary;

    public teacher (String subject, double salary,String name, int ID){
        super(name, ID);
        this.subject=subject;
        this.salary=salary;

    }

    @Override
    public void payamount() {
        System.out.println(" Name "+ "received Salary: "+ salary);
        
    }

    @Override
    public void showdetails() {
       
        System.out.println("Name: " + name+ "\n" + "salary: "+salary+ "ID: " + id +" Subject: "+ subject);
    }
    public double getsalary(){
        return salary;

    }
    public void setSalary(double salary){
        this.salary=salary;

    }
    
}

public class miniproject {
    public static void main(String[] args) {
        
   
        
        student s1 = new student("Ali", 101, "CS101", 50000);
        teacher t1 = new teacher("OOP",  900000, "MR.khan", 109);


      
        
               // Polymorphism - using parent type for child object
        person p1 = s1;
        person p2 = t1;

        p1.showdetails(); // calls Student's version
        p2.showdetails(); // calls Teacher's version


        
        

    }

}
