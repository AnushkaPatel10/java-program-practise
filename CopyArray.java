public class CopyArray {
    public static void main(String[] args) {
        int[] original = {2, 5, 8, 1, 4}; // original array
        int[] copy = new int[original.length]; // new array of same size

        // Copy elements
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i];
        }

        // Print copied array
        System.out.print("Copied array: ");
        for (int i = 0; i < copy.length; i++) {
            System.out.print(copy[i] + " ");
        }
    }
}

