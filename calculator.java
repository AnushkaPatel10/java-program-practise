import java.util.Scanner;

public class calculator { // Class name should start with uppercase
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter an operator (+, -, *, /, %): ");
        char operator = sc.next().charAt(0);

        switch (operator) {
            case '+':
                System.out.println("Addition: " + (a + b));
                break;

            case '-':
                System.out.println("Subtraction: " + (a - b));
                break;

            case '*':
                System.out.println("Multiplication: " + (a * b));
                break;

            case '/':
                if (b != 0) {
                    System.out.println("Division: " + (a / b));
                } else {
                    System.out.println("Error: Cannot divide by zero");
                }
                break;

            case '%':
                if (b != 0) {
                    System.out.println("Modulus: " + (a % b));
                } else {
                    System.out.println("Error: Cannot perform modulus by zero");
                }
                break;

            default:
                System.out.println("Invalid operator");
        }

        sc.close(); // Close scanner to avoid resource leaks
    }
}
