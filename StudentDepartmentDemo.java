class Department {
    String deptName;
    String hodName;

    Department(String deptName, String hodName) {
        this.deptName = deptName;
        this.hodName = hodName;
    }

    void displayDepartment() {
        System.out.println("Department Name: " + deptName);
        System.out.println("Head of Department: " + hodName);
    }
}

class Student {
    int rollNo;
    String name;
    Department department; // Aggregation (Student has-a Department)

    Student(int rollNo, String name, Department department) {
        this.rollNo = rollNo;
        this.name = name;
        this.department = department;
    }

    void displayStudent() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Department Details:");
        department.displayDepartment();
    }
}

public class StudentDepartmentDemo {
    public static void main(String[] args) {
        Department dept = new Department("Computer Science", "Dr. Smith");
        Student student = new Student(101, "Alice Johnson", dept);

        student.displayStudent();
    }
}
