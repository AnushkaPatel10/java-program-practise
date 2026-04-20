import java.util.Scanner;

public class SumOfNNaturalNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input N
        System.out.print("Enter a positive number N: ");
        int N = sc.nextInt();

        int sum = 0;

        // Calculate sum using for loop
        for (int i = 1; i <= N; i++) {
            sum += i; // same as sum = sum + i
        }

        // Print the result
        System.out.println("Sum of first " + N + " natural numbers is: " + sum);

        sc.close();
    }
}

