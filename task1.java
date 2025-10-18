class Distance {
    // 1. Data Members
    private int feet;
    private int inches;

    // 2. No-argument Constructor
    public Distance() {
        this.feet = 0;
        this.inches = 0;
    }

    // 3. Two-argument Constructor
    public Distance(int feet, int inches) {
        this.feet = feet;
        this.inches = inches;
    }

    // 4. Setters
    public void setFeet(int feet) {
        this.feet = feet;
    }

    public void setInches(int inches) {
        this.inches = inches;
    }

    // 5. Getters
    public int getFeet() {
        return feet;
    }

    public int getInches() {
        return inches;
    }

    // 6. Display method
    public void display() {
        System.out.println(feet + " feet " + inches + " inches");
    }

    // 7. Method to Add Two Distance Objects
    public Distance addDistance(Distance d) {
        int newFeet = this.feet + d.feet;
        int newInches = this.inches + d.inches;

        // return new Distance object with result
        return new Distance(newFeet, newInches);
    }
}

// ------------ Testing Class -------------
public class task1 {
    public static void main(String[] args) {
        // Create objects
        Distance d1 = new Distance(5, 8);   // 5 feet 8 inches
        Distance d2 = new Distance(3, 10);  // 3 feet 10 inches

        System.out.print("First Distance: ");
        d1.display();

        System.out.print("Second Distance: ");
        d2.display();

        // Add two distances
        Distance d3 = d1.addDistance(d2);

        System.out.print("Added Distance: ");
        d3.display();
    }
}
