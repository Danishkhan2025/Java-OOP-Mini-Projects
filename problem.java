class car {
    String model;
    int year;
    String color;

    public void displayinfo() {
        System.out.println("model of the car is : " + model);
        System.out.println("The year of the car: " + year);
        System.out.println(" The color of car is: " + color);
    }
}

public class problem {
    public static void main(String[] args) {
        car c1 = new car();
        c1.color = "Pink";
        c1.model = "25";
        c1.year = 2025;
        car c2 = new car();
        c2.color = "blue ";
        c2.model = "24";
        c2.year = 2024;
        c1.displayinfo();
        c2.displayinfo();
        
    }
}

