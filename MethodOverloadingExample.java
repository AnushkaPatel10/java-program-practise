// MethodOverloadingExample.java 
public class MethodOverloadingExample { 
    // Method 1: Square of an integer 
    public int square(int num) { 
        return num * num; 
    } 

    // Method 2: Square of a double 
    public double square(double num) { 
        return num * num; 
    } 

    public static void main(String[] args) { 
        MethodOverloadingExample obj = new MethodOverloadingExample(); 

        // Call square(int) 
        System.out.println("Square of 5 (int): " + obj.square(5)); 

        // Call square(double) 
        System.out.println("Square of 3.5 (double): " + obj.square(3.5)); 
    } 
}
