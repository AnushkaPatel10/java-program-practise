public class IncrementExample {
    public static void main(String[] args) {
        int i = 5;

        // Pre-increment: ++i
        int pre = ++i;  // First increase i, then use it
        System.out.println("After pre-increment (++i):");
        System.out.println("i = " + i);
        System.out.println("pre = " + pre);

        // Reset i for post-increment example
        i = 5;

        // Post-increment: i++
        int post = i++; // First use i, then increase it
        System.out.println("\nAfter post-increment (i++):");
        System.out.println("i = " + i);
        System.out.println("post = " + post);
    }
}
