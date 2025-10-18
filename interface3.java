interface bicycle{
    int a=45;
    void applyBrake(int dececrement);
    void speedup(int increment);


}
class Ayancycle implements bicycle{
    void blowhorn()
    {
        System.out.println(" pee pee poo poo");
    }
    public void applyBrake(int dececrement){
        System.out.println(" applying brake");

    }
     public void speedup(int increment){
        System.out.println("applying speed");

    }

}


public class interface3 {
    public static void main(String[] args) {
        Ayancycle cycleharry=new Ayancycle();
        cycleharry.applyBrake( 1);
        System.out.println(cycleharry.a);
        
    }
    
}
