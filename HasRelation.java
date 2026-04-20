// Address.java
class Address {
    String city;
    String state;
    String pincode;

    // Constructor
    public Address(String city, String state, String pincode) {
        this.city = city;
        this.state = state;
        this.pincode = pincode;
    }

    // Method to display address details
    void displayAddress() {
        System.out.println("City: " + city);
        System.out.println("State: " + state);
        System.out.println("Pincode: " + pincode);
    }
}

// Employee.java
class Employee {
    int id;
    String name;
    Address address; // Aggregation (Employee "has-a" Address)

    // Constructor
    public Employee(int id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    // Method to display employee details
    void displayEmployee() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Address Details:");
        address.displayAddress();
    }
}

// Main class
public class HasRelation {
    public static void main(String[] args) {
        // Create Address object
        Address addr = new Address("New York", "New York", "10001");

        // Create Employee object with Address
        Employee emp = new Employee(101, "John Doe", addr);

        // Display complete employee details
        emp.displayEmployee();
    }
}
