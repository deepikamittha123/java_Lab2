// Abstract class Shape
abstract class Shape {
    // Abstract method to be implemented by subclasses
    abstract void calculateArea();

    // Concrete method
    void display() {
        System.out.println("Displaying shape area:");
    }
}

// Circle class derived from Shape
class Circle extends Shape {
    private double radius;

    // Constructor
    Circle(double radius) {
        this.radius = radius;
    }

    // Override calculateArea method
    @Override
    void calculateArea() {
        double area = Math.PI * radius * radius;
        System.out.printf("Area of Circle: %.1f\n", area);
    }
}

// Rectangle class derived from Shape
class Rectangle extends Shape {
    private double length;
    private double width;

    // Constructor
    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Override calculateArea method
    @Override
    void calculateArea() {
        double area = length * width;
        System.out.printf("Area of Rectangle: %.1f\n", area);
    }
}

// Main class to test the shapes
public class Main {
    public static void main(String[] args) {
        Shape circle = new Circle(5.0);           // Circle with radius 5.0
        Shape rectangle = new Rectangle(4.0, 5.0); // Rectangle with length 4.0 and width 5.0

        circle.display();
        circle.calculateArea();   // Should print "Area of Circle: 78.5"
    
        rectangle.calculateArea(); // Should print "Area of Rectangle: 20.0"
    }
}
