// Abstract base class
abstract class Shape {
    // Abstract method (must be implemented by subclasses)
    public abstract void draw();

    // Concrete method
    public void info() {
        System.out.println("This is a shape.");
    }
}

// Subclass: Circle
class Circle extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a circle.");
    }
}

// Subclass: Square
class Square extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a square.");
    }
}

// Subclass: Triangle
class Triangle extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a triangle.");
    }
}

// Main class with entry point
public class TestShapes {
    public static void main(String[] args) {
        // Create Shape references pointing to different subclass objects
        Shape circle = new Circle();
        Shape square = new Square();
        Shape triangle = new Triangle();

        // Demonstrate polymorphic behavior
        System.out.println("Circle:");
        circle.info();
        circle.draw();

        System.out.println("\nSquare:");
        square.info();
        square.draw();

        System.out.println("\nTriangle:");
        triangle.info();
        triangle.draw();
    }
}
