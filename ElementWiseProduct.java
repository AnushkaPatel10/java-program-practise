public class ElementWiseProduct {
    public static void main(String[] args) {
        // Example 2x3 matrices
        int[][] matrix1 = {
            {1, 2, 3},
            {4, 5, 6}
        };
        int[][] matrix2 = {
            {7, 8, 9},
            {10, 11, 12}
        };

        int rows = matrix1.length;
        int cols = matrix1[0].length;

        int[][] product = new int[rows][cols];

        // Calculate element-wise product
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                product[i][j] = matrix1[i][j] * matrix2[i][j];
            }
        }

        // Print the product matrix
        System.out.println("Element-wise product of the two matrices:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(product[i][j] + " ");
            }
            System.out.println();
        }
    }
}

