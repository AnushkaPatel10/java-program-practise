import java.util.Scanner;

public class CheckNumberRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Check if number is between 10 and 50
        if (num >= 10 && num <= 50) {
            System.out.println(num + " is between 10 and 50.");
        } else {
            System.out.println(num + " is NOT between 10 and 50.");
        }

        sc.close();
    }
}

