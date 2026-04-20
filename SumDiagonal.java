public class SumDiagonal {
    public static void main(String[] args) {
        // Example 3x3 square matrix
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int sumPrimary = 0;   // sum of primary diagonal
        int sumSecondary = 0; // sum of secondary diagonal
        int n = matrix.length; // number of rows (or columns)

        for (int i = 0; i < n; i++) {
            sumPrimary += matrix[i][i];           // primary diagonal
            sumSecondary += matrix[i][n - 1 - i]; // secondary diagonal
        }

        System.out.println("Sum of primary diagonal: " + sumPrimary);
        System.out.println("Sum of secondary diagonal: " + sumSecondary);
    }
}

