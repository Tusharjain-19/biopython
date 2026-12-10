class Student {
    static int count;
    String name;

    static {
        count = 0;
        System.out.println("Static block executed");
    }

    {
        System.out.println("Instance block executed");
    }

    Student(String name) {
        this.name = name;
        count++;
        System.out.println("Constructor executed for " + name);
    }

    // overloaded static methods
    static void showInfo(int roll) {
        System.out.println("Roll: " + roll);
    }

    static void showInfo(String name, double marks) {
        System.out.println("Name: " + name + ", Marks: " + marks);
    }

    // overloaded non-static methods
    void display() {
        System.out.println("Student: " + name);
    }

    void display(int age) {
        System.out.println("Student: " + name + ", Age: " + age);
    }
}

public class Program5 {
    public static void main(String[] args) {
        Student s1 = new Student("Amit");
        Student s2 = new Student("Neha");
        Student s3 = new Student("Rahul");
        Student.showInfo(101);
        Student.showInfo("Amit", 89.5);
        s1.display();
        s2.display(20);
        System.out.println("Total students: " + Student.count);
    }
}
/*
Output explanation:
1. "Static block executed" prints only ONCE, when the class is first loaded.
2. For each object, the instance block runs FIRST, then the constructor.
So "Instance block" + "Constructor" print 3 times (once per object).
3. Static methods are called with the class name; overloading is decided by
the number and type of arguments.
4. Non-static display() methods are called on objects.
*/
