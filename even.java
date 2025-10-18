class eventhread extends Thread{
    public void  run(){
        for(int i=2;i<=10; i+=2){
            System.out.println("Even: "+i);
        }
    }
}
class oddthread extends Thread{
    public void run(){
        for(int i=1;i<=10; i+=2){
            System.out.println("Odd: "+ i);
        }
    }
}

public class even {
    public static void main(String[] args) {
        eventhread even= new eventhread();
        oddthread odd=new oddthread();
        even.start();
        odd.start();

        try {
            even.join();
            
        } catch (Exception e) {
            // TODO: handle exception
        }
        
    }
    
}
