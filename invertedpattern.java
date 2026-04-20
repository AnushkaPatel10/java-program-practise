public class invertedpattern {
    public static void main(String[] args) {
        int n = 5;

        // First pattern: Inverted triangle of stars
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Second pattern: Right-aligned triangle of stars
        int m = 6;
        for (int i = m; i >= 1; i--) {
            for (int j = 1; j < i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j <= m - i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

