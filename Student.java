// File: college/students/Student.java
package college.students;

public class Student {
    public String name = "Deepika";        // Public - accessible anywhere
    protected int rollNo = 21;         // Protected - accessible in same package or subclass
    private double marks = 89.5;        // Private - accessible only within the class

    public void displayPublic() {
        System.out.println("Name: " + name);
    }

    protected void displayProtected() {
        System.out.println("Roll No: " + rollNo);
    }

    private void displayPrivate() {
        System.out.println("Marks: " + marks);
    }

    // Method to show private member access inside class
    public void showPrivateData() {
        displayPrivate();
    }
}
