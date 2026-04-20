// MethodOverloading.java 
class Student { 
String name; 
int age; 
Student(String name, int age) { 
this.name = name; 
this.age = age; 
} 
} 
public class MethodOverloading { 
// Overloaded method 1: accepts String 
public void display(String str) { 
System.out.println("String argument: " + str); 
} 
// Overloaded method 2: accepts StringBuffer 
public void display(StringBuffer sb) { 
System.out.println("StringBuffer argument: " + sb); 
} 
// Overloaded method 3: accepts custom object (Student) 
public void display(Student s) { 
System.out.println("Student object: Name = " + s.name + ", Age = " + s.age); 
} 
public static void main(String[] args) { 
MethodOverloading obj = new MethodOverloading(); 
// Passing String 
obj.display("Hello Java"); 
// Passing StringBuffer 
StringBuffer sb = new StringBuffer("Hello OOP"); 
obj.display(sb); 
// Passing Student object 
Student st = new Student("anushka", 19); 
obj.display(st); 
} 
} 
