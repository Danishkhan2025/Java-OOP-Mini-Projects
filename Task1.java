// Address class
class Address {
    private String streetNo;
    private String houseNo;
    private String city;
    private String code;

    // Constructor
    public Address(String streetNo, String houseNo, String city, String code) {
        this.streetNo = streetNo;
        this.houseNo = houseNo;
        this.city = city;
        this.code = code;
    }

    // Getter and Setter methods
    public String getStreetNo() {
        return streetNo;
    }

    public void setStreetNo(String streetNo) {
        this.streetNo = streetNo;
    }

    public String getHouseNo() {
        return houseNo;
    }

    public void setHouseNo(String houseNo) {
        this.houseNo = houseNo;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    // Display method
    public void showAddress() {
        System.out.println("Street No: " + streetNo);
        System.out.println("House No: " + houseNo);
        System.out.println("City: " + city);
        System.out.println("Code: " + code);
    }
}

// Person class
class Person {
    private String name;
    private Address address; // Has-A relationship (Person has an Address)

    // Constructor
    public Person(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    // Getter and Setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    // Display method
    public void showPersonInfo() {
        System.out.println("Name: " + name);
        System.out.println("Address Details:");
        address.showAddress(); // Call Address’s show method
    }
}

// Test class
public class Task1 {
    public static void main(String[] args) {
        // Create an Address object
        Address addr = new Address("Street 5", "House 21", "Sahiwal", "57000");

        // Create a Person object and give it an Address
        Person person = new Person("Dani Shah", addr);

        // Display information
        person.showPersonInfo();
    }
}
