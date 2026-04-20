public class SumOfArray {
    public static void main(String[] args) {
        int[] numbers = {2, 5, 8, 10, 3}; // example array
        int sum = 0;

        // Loop through the array and add each element
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i]; // sum = sum + numbers[i]
        }

        System.out.println("Sum of array elements: " + sum);
    }
}

