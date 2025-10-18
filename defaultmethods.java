interface mycamera {
    void takesnap();
    void recordvedio();
    private void greet(){
        System.out.println("Good Morning!!!");
    }
    default void record4kveido() {
        greet();
        System.out.println("Recording in 4K...............");
    }

}

interface mywifi {
    String[] getNetworks();

    void connectTogetNetworks(String network);

}

class mycellphone {
    void callNo(int phonenumber) {
        System.out.println("calling phone number" + phonenumber);
    }

    void pickcall() {
        System.out.println("connecting..............");
    }
    // void takesnap(){
    // System.out.println("taking snap");

    // }

}

class mysmartphone extends mycellphone implements mywifi, mycamera {
    public void takesnap() {
        System.out.println("taking snap");
    }

    public void recordvedio() {
        System.out.println("recording.............");
    }

    // public void record4kveido() {
    //     System.out.println("taking snap and record in 4k");
    // }

    public String[] getNetworks() {
        System.out.println("getting list of n etworks");
        String[] networkList = { "dani", " danish", "velle log" };
        return networkList;

    }

    @Override
    public void connectTogetNetworks(String network) {

        System.out.println("connecting to " + network);
    }

}

public class defaultmethods {
    public static void main(String[] args) {
        mysmartphone ms = new mysmartphone();
        ms.record4kveido();
        String[] ar = ms.getNetworks();
        for (String item : ar) {
            System.out.println(item);

        }
    }

}
