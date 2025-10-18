class messagethread extends Thread{
    String message;


    messagethread(String message){
        this.message=message;
        
    }

    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("this message "+i);
            try {
                sleep(5000);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        
        }
    }

}

                 
public class message {
    public static void main(String[] args) {
        messagethread t1=new messagethread("Hello  from thread");
        t1.start();
    }
    
}
