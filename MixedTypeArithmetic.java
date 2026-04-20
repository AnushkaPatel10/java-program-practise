public class MixedTypeArithmetic {
    public static void main(String[] args) {
        int i = 5;          // int
        float f = 4.5f;     // float
        double d = 3.2;     // double

        // Perform arithmetic operation
        double result = i + f + d;

        // Print the values and result
        System.out.println("int value: " + i);
        System.out.println("float value: " + f);
        System.out.println("double value: " + d);
        System.out.println("Result of i + f + d: " + result);
    }
}

