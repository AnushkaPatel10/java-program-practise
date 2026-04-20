// Define Student class
class Student {
    String name;
    int age;

    // Constructor to initialize Student
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display student details
    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
    }
}

// Main class
public class StudentDemo {
    public static void main(String[] args) {
        // Create Student object
        Student student1 = new Student("Alice", 20);

        // Display student details
        student1.displayDetails();
    }
}
