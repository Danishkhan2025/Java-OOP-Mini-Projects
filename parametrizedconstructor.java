
// public class parametrizedconstructor {
//    String name;
//    int age;

//    parametrizedconstructor(String n, int a){
//     name=n;
//     age=a;

//    }
//    void display(){
//     System.out.println("Name: "+ name);
//     System.out.println("age: "+ age);
//    }

//    public static void main(String[] args) {
//     parametrizedconstructor pc=new parametrizedconstructor("Danish", 12);
//     pc.display();
//    }
// }
class car {
   String name;
   int year;

   car(String m, int n) {
      name = m;
      year = n;

   }

   void display() {
      System.out.println("Car model: " + name);
      System.out.println("Car year: " + year);
   }

   public static void main(String[] args) {
      car c1 = new car("Honda", 2025);
      c1.display();
   }

}
