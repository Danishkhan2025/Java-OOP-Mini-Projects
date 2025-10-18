
class HotDogStand {
    // Encapsulated variables
    private int standID;
    private int hotDogsSold;

    // Constructor
    public HotDogStand(int standID, int hotDogsSold) {
        this.standID = standID;
        this.hotDogsSold = hotDogsSold;
    }

    // Method to increment hot dogs sold
    public void justSold() {
        hotDogsSold++;
    }

    // Getter for hotDogsSold
    public int getHotDogsSold() {
        return hotDogsSold;
    }

    // Getter for standID
    public int getStandID() {
        return standID;
    }
}

// Runner class
public class HotDogStandRunner {
    public static void main(String[] args) {
        // Create 3 hot dog stands
        HotDogStand h1 = new HotDogStand(101, 10);
        HotDogStand h2 = new HotDogStand(102, 5);
        HotDogStand h3 = new HotDogStand(103, 8);

        // Sell hot dogs
        h1.justSold();
        h1.justSold();
        h2.justSold();
        h3.justSold();
        h3.justSold();
        h3.justSold();

        // Display results
        System.out.println("Stand " + h1.getStandID() + " sold: " + h1.getHotDogsSold());
        System.out.println("Stand " + h2.getStandID() + " sold: " + h2.getHotDogsSold());
        System.out.println("Stand " + h3.getStandID() + " sold: " + h3.getHotDogsSold());
    }
}

