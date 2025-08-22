package mypackage;

import college.students.Student;

public class Test {
    public static void main(String[] args) {
        Student s = new Student();

        System.out.println("Accessing public member:");
        s.displayPublic();   // ✅ works

        System.out.println("\nAccessing private member through public method:");
        s.showPrivateData(); // ✅ works

        System.out.println("\nAccessing protected member via subclass:");
        StudentChild sc = new StudentChild();
        sc.accessProtected(); // ✅ works (protected via subclass)
    }
}
