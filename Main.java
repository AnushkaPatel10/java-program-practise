class Vehicle {
    public final void start() {
        System.out.println("Vehicle is starting...");
    }
}

class Car extends Vehicle {
   // public void start() { 
       // System.out.println("Car starts with key ignition"); 
} 
// Cannot override the final start() method here


public class Main {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();  // Output: Vehicle is starting...
    }
}

