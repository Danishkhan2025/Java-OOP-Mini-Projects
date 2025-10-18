class A extends Thread {
    public void fun() {
        for(int i=0;i<5;i++){
            System.out.println("Danish");
            try {
                sleep(10000);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }
}

public class multithread {
    public static void main(String[] args) throws InterruptedException {
        A t=new A();
        t.fun();
        for(int i=0;i<5;i++){

            System.out.println("Ali");
            Thread.sleep(10000);
        }
    }

}
