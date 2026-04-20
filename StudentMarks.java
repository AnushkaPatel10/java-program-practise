public class StudentMarks {
    public static void main(String[] args) {
        int[] marks = {5, 6, 7, 88, 9};
        System.out.println("Student Marks out of 10 :");
       // for (int i = 0; i < marks.length; i++) {
       for (int i = 0; i < 5; i++) {
            System.out.println("Student " + (i + 1) + ": " + marks[i]);
        }
    }
}

