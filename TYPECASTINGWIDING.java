// Java program to convert a double value to int
// and print the result

public class TYPECASTINGWIDING {
    public static void main(String[] args) {
        // Declare and initialize a double value
        double doubleValue = 45.987;

        // Print the double value before conversion
        System.out.println("Before conversion:");
        System.out.println("double value = " + doubleValue);

        // Convert double to int (explicit type casting)
        int intValue = (int) doubleValue;

        // Print the int value after conversion
        System.out.println("\nAfter conversion:");
        System.out.println("int value = " + intValue);
    }
}

