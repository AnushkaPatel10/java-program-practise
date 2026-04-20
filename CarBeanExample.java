// JavaBean class
class Car {
    private String brand;
    private String model;
    private double mileage;

    // Getter and Setter for brand
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }

    // Getter and Setter for model
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }

    // Getter and Setter for mileage
    public double getMileage() {
        return mileage;
    }
    public void setMileage(double mileage) {
        this.mileage = mileage;
    }
}

// Main class to demonstrate JavaBean
public class CarBeanExample {
    public static void main(String[] args) {
        // Create Car object
        Car car = new Car();

        // Set values using setters
        car.setBrand("Toyota");
        car.setModel("Corolla");
        car.setMileage(18.5);

        // Access values using getters
        System.out.println("Car Brand: " + car.getBrand());
        System.out.println("Car Model: " + car.getModel());
        System.out.println("Car Mileage: " + car.getMileage());

        // Modify data using setters
        car.setMileage(19.2);
        System.out.println("Updated Car Mileage: " + car.getMileage());
    }
}

