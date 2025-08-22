// Base class
class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

// Derived class Dog
class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog Barks");
    }
}

// Derived class Cat
class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat Meows");
    }
}

// Main class
public class PolymorphismOverride {
    public static void main(String[] args) {
        // Superclass reference, subclass object
        Animal a;

        a = new Dog(); // Dog object
        a.sound();     // Calls Dog's overridden method

        a = new Cat(); // Cat object
        a.sound();     // Calls Cat's overridden method
    }
}
