public class Stringtointeger {
    public static void main(String[] args) {
        String s = "123";              // String value

        // Convert String to Integer
        int num = Integer.parseInt(s); // or Integer.valueOf(s)
        //Integer.parseInt(s) → Converts the String "123" into an int value 123

        // Add 10 to the converted integer
        int result = num + 10;

        // Print the final result
        System.out.println("Original String: " + s);
        System.out.println("After adding 10: " + result);
    }
}

