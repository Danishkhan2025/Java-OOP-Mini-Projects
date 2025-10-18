class students{
    String name;
    String course;
    int marks;

    void displayresult(){
        System.out.println("Name of student: "+ name);
        System.out.println("Course of student:"+ course);
        System.out.println("marks of course:  "+marks);
    }

}
public class problem1{
    public static void main(String[] args) {
        students s1=new students();
        s1.name="Danish";
        s1.course="ict";
        s1.marks=78;
         students s2=new students();
         s2.name="Awais";
         s2.course="psychology";
         s2.marks=99;
         s1.displayresult();
         s2.displayresult();



        
    }
}
