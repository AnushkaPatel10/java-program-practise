import java.util.Arrays;

public class secondlargestnumberinarray {
    public static void main(String[] args) {
        int arr[]={6,4,22,11,3};
         if (arr.length < 2) {
            System.out.println("Array must have at least two elements.");
            return;
        }

        Arrays.sort(arr); // Sort the array in ascending order
        int secondLargest = arr[arr.length - 2]; // Second last element
        System.out.println("Second largest element is: " + secondLargest);
    }

    }

