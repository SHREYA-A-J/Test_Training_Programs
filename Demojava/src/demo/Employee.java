package demo;

public class Employee {

    // Declare values (fields)
    private int id;
    private String name;
    private String department;

    // Default constructor
    public Employee() {
    }

    // Parameterized constructor
    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    // Method to return values in a formatted string
    public String getEmployeeDetails() {
        return "Employee [ID=" + id + ", Name=" + name + ", Department=" + department + "]";
    }

    // Example usage
    public static void main(String[] args) {
        Employee emp = new Employee(101, "Varshith", "IT");
        System.out.println(emp.getEmployeeDetails());
    }
}
