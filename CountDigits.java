public class CountDigits {
    public static void main(String[] args) {
        int num = 12345; // number to check
        int count = 0;

        int n = Math.abs(num); // handle negative numbers

        while (n > 0) {
            n = n / 10; // remove last digit
            count++;
        }

        System.out.println("Number of digits in " + num + " is: " + count);
    }
}

