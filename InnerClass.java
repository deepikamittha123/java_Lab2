// Interface for anonymous class demonstration
interface MyInterface {
    void display();
}

// Outer class
class Outer {

    // Inner class
    class Inner {
        void show() {
            System.out.println("This is inner class.");
        }
    }

    // Method to demonstrate accessing Inner class
    void accessInner() {
        Inner innerObj = new Inner();
        innerObj.show();
    }
}

public class InnerClass {
    public static void main(String[] args) {

        // Accessing inner class from outer class
        Outer outerObj = new Outer();
        outerObj.accessInner();

        // Anonymous inner class implementing interface
        MyInterface obj = new MyInterface() {
            public void display() {
                System.out.println("This is anonymous class.");
            }
        };
        obj.display();
    }
}
