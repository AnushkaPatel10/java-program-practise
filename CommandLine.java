// CommandLine.java 
public class CommandLine { 
public static void main(String[] args) { 
// Check if any arguments are passed 
if (args.length > 0) { 
System.out.println("Command line arguments are:"); 
for (int i = 0; i < args.length; i++) { 
System.out.println("Argument " + (i + 1) + ": " + args[i]); 
} 
} else { 
System.out.println("No command line arguments provided!"); 
} 
} 
}
