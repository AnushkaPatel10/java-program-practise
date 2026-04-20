


class Employee { 
public Employee getDetails() { 
System.out.println("Returning an Employee"); 
return new Employee(); 
} 
} 
class Manager extends Employee { 
//Override 
public Manager getDetails() {   // Covariant return type 
System.out.println("Returning a Manager"); 
return new Manager(); 
} 
} 
public class covariantvariable { 
public static void main(String[] args) { 
Employee e = new Employee(); 
Employee m = new Manager(); 
e.getDetails();   
m.getDetails();   
} 
}