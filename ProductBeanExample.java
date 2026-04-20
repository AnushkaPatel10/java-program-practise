class Product {
    private int id;
    private String name;
    private double price;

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

    // Getter and Setter for price
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

public class ProductBeanExample {
    public static void main(String[] args) {
        Product p = new Product();  // creating object

        // setting values using setter methods
        p.setId(101);
        p.setName("Laptop");
        p.setPrice(55000.75);

        // getting values using getter methods
        System.out.println("Product ID: " + p.getId());
        System.out.println("Product Name: " + p.getName());
        System.out.println("Product Price: " + p.getPrice());
    }
}

