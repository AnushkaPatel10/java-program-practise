// SquareExample.java 
public class SquareExample { 
public static void main(String[] args) { 
if (args.length > 0) { 
// Convert the first command line argument from String to int 
int num = Integer.parseInt(args[0]); 
// Calculate square 
int square = num * num; 
// Print result 
System.out.println("The square of " + num + " is: " + square); 
} else { 
System.out.println("Please provide a number as a command line argument!"); 
} 
} 
} 
