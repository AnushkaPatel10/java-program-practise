public class sumofarray {
    public static void main(String[] args) {
        int[] marks = {8, 9, 7, 8, 9};
        int sum = 0;
        for (int i = marks.length-1;i>=0; i--) {
            sum += marks[i];
        }
        System.out.println("Sum of all marks: " + sum);
    }
}

