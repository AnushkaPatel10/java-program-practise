// JavaBean class
class Customer {
    private int id;
    private String name;
    private String email;

    // Getter and Setter for id
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    // Getter and Setter for name
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for email
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}

// Main class to test Customer bean
public class CustomerBeanExample {
    public static void main(String[] args) {
        // Creating Customer object
        Customer c = new Customer();

        // Setting values
        c.setId(101);
        c.setName("Alice");
        c.setEmail("alice@example.com");

        // Displaying values
        System.out.println("Customer ID: " + c.getId());
        System.out.println("Customer Name: " + c.getName());
        System.out.println("Customer Email: " + c.getEmail());
    }
}
