// Java program to convert an int value to double
// and print both values before and after conversion

public class TypeCastingNarrowing {
    public static void main(String[] args) {
        // Declare and initialize an int variable
        int intValue = 25;

        // Print the int value before conversion
        System.out.println("Before conversion:");
        System.out.println("int value = " + intValue);

        // Convert int to double
        double doubleValue = (double) intValue;
        float floatValue = (float) intValue;

        // Print the double value after conversion
        System.out.println("\nAfter conversion:");
        System.out.println("double value = " + doubleValue);
        System.err.println("float value = " + floatValue);
    }
}

