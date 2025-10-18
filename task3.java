
class Fraction {
    private int numerator;
    private int denominator;

    // No-argument constructor
    public Fraction() {
        numerator = 0;
        denominator = 1; // avoid dividing by zero
    }

    // Two-argument constructor
    public Fraction(int n, int d) {
        numerator = n;
        if (d != 0) {
            denominator = d;
        } else {
            denominator = 1; // if denominator is 0, set to 1
            System.out.println("Denominator cannot be zero, set to 1");
        }
    }

    // Setter methods
    public void setNumerator(int n) {
        numerator = n;
    }

    public void setDenominator(int d) {
        if (d != 0) {
            denominator = d;
        } else {
            System.out.println("Denominator cannot be zero");
        }
    }

    // Getter methods
    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    // Display method
    public void display() {
        System.out.println(numerator + "/" + denominator);
    }

    // Equals method
    public boolean equals(Fraction f) {
        return (this.numerator * f.denominator) == (this.denominator * f.numerator);
    }
}

public class task3 {
    public static void main(String[] args) {
        // Create first fraction
        Fraction f1 = new Fraction(1, 2); // 1/2
        f1.display();

        // Create second fraction
        Fraction f2 = new Fraction(2, 4); // 2/4
        f2.display();

        // Check if equal
        boolean result = f1.equals(f2);
        System.out.println("Are the two fractions equal? " + result);

        // Change fraction using setters
        f1.setNumerator(3);
        f1.setDenominator(6);
        f1.display();

        System.out.println("Now f1 equals f2? " + f1.equals(f2));
    }
}
