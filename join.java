class A extends Thread {
    public void run() {
        String n = Thread.currentThread().getName();
        for (int i = 0; i <= 2; i++) {
            System.out.println(n);
        }
    }
}

public class join {

    public static void main(String[] args) {
        A t1 = new A();
        A t2 = new A();
        A t3 = new A();

        t1.setName("thread 1");
        t2.setName("thread 2");
        t3.setName("thread 3");

        t2.start();
        try {
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        t1.start();
        t3.start();
        for (int i = 0; i <= 2; i++) {
            System.out.println("danish");
        }
        try {
            t1.join();
        } catch (Exception e) {

        }
    }
    
}
