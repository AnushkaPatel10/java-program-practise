public class EvenOddCount {
    public static void main(String[] args) {
        int[] arr = {2, 5, 8, 1, 4, 7}; // example array
        int evenCount = 0;
        int oddCount = 0;

        // Loop through the array
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                evenCount++; // increment even count
            } else {
                oddCount++;  // increment odd count
            }
        }

        // Print results
        System.out.println("Number of even elements: " + evenCount);
        System.out.println("Number of odd elements: " + oddCount);
    }
}

