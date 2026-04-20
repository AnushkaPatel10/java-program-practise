public class largestandsmallestinarray {
    public static void main(String[] args) {
        int[] marks = {85, 90, 76, 88, 92};

        int max = marks[0]; 
        int min = marks[0]; 

        for (int i= marks.length-1;i>=0; i--) {
            if (marks[i] > max) {
                max = marks[i]; 
            }
            if (marks[i] < min) {
                min = marks[i];
            }
        }

        System.out.println("Largest element: " + max);
        System.out.println("Smallest element: " + min);
    }
}
