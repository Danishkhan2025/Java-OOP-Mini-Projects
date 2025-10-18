class rectangle {
    int length;
    int width;

    public int area() {
        return length * width;

    }

    public int perimeter() {
        return 2 * (length * width);
    }
}
public class problem4 {
    public static void main(String[] args) {
        rectangle r1 = new rectangle();
        r1.length = 6;
        r1.width = 7;
        System.out.println("Area: "+r1.area());
        System.out.println("Perimeter: "+r1.perimeter());
    }

}
