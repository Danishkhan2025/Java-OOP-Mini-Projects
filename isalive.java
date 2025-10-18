class alive extends Thread{
    public void run(){
        System.out.println("is alive method program");
    }
}

public class isalive {
    public static void main(String[] args) {
        alive t1=new alive();
        alive t2=new alive();


        
        System.out.println(t1.isAlive());
        t1.start();
        System.out.println(t1.isAlive());
        t2.start();
        System.out.println(t1.isAlive());
    }
    
}
