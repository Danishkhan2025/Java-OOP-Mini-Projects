class employee {
    private String name;
    private int salary;
    private int id;

    public void setName(String name) {

        this.name = name;

    }

    public String getName() {
        return name;

    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getSalary() {
        return salary;
    }

    public void setId(int id) {
        this.id = id;

    }

    public int getid() {
        return id;
    }

    public void display() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'display'");
    }
}

public class Employeesetget {
    public static void main(String[] args) {
        employee e1 = new employee();
        e1.setId(065);
        e1.setName("zayeem");
        e1.setSalary(7000);
        System.out.println("Name: " + e1.getName());
        System.out.println("Id: " + e1.getid());
        System.out.println("Salary: " + e1.getSalary());

        e1.setSalary(8000);
        System.out.println("Updated Salary: "+e1.getSalary());

    }
}