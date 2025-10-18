class prioritythread extends Thread {
    public void run() {
        String n = Thread.currentThread().getName();
        System.out.println(n);
    }

}

public class priorityt {
    public static void main(String[] args) {
        prioritythread t1 = new prioritythread();
        prioritythread t2 = new prioritythread();
        prioritythread t3 = new prioritythread();

        t2.setName("medium priority ");
        t1.setName("low priority ");
        t3.setName("high priority ");

        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MAX_PRIORITY);

        t1.start();
        t2.start();
        t3.start();

    }

}
