import java.util.Scanner;

public class ReverseInteger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number
        System.out.print("Enter an integer: ");
        int num = sc.nextInt();
        int originalNum = num; // store original number
        int reversed = 0;

        // Handle negative numbers
        num = Math.abs(num);

        // Reverse the number using while loop
        while (num > 0) {
            int digit = num % 10;      // get last digit
            reversed = reversed * 10 + digit; // append digit
            num /= 10;                 // remove last digit
        }

        // Restore negative sign if needed
        if (originalNum < 0) {
            reversed = -reversed;
        }

        System.out.println("Reversed number: " + reversed);

        sc.close();
    }
}

