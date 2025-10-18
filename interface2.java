import java.text.Annotation;
interface animal {
    void makeSound();
}
class dog implements animal {
    public void makeSound() {
        System.out.println(" Dog says:  Woof ");
    }
}
class cat implements animal{
    public void makeSound(){
        System.out.println(" cat says: Meow");
    }
}
public class interface2 {

    public static void main(String[] args) {
        animal dog=new dog();
        animal cat =new cat();
        dog.makeSound();
        cat.makeSound();
    }
}