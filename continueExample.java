import java.util.*;

public class continueExample { // Changed class name to a valid identifier
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            if (i == 5) {
                continue; // Skip the iteration when i is 5
            }
            System.out.println(i);
        }

        sc.close(); // Close the scanner to avoid resource leaks
    }
}
