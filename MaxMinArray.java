public class MaxMinArray {
    public static void main(String[] args) {
        int[] numbers = {12, 5, 8, 20, 3}; // example array

        int max = numbers[0]; // assume first element is max
        int min = numbers[0]; // assume first element is min

        // Loop through the array
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i]; // update max
            }
            if (numbers[i] < min) {
                min = numbers[i]; // update min
            }
        }

        System.out.println("Maximum element: " + max);
        System.out.println("Minimum element: " + min);
    }
}