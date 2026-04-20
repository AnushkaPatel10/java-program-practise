public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {2, 5, 8, 10, 3};
        int key = 8;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                found = true;
                System.out.println(key + " found at index " + i);
                break;
            }
        }

        if (!found) {
            System.out.println(key + " not found in the array.");
        }
    }
}

