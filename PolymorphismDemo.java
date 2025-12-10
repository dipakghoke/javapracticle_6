/*
 * Program demonstrating Inheritance and Runtime Polymorphism
 */

// Base Class (Parent Class)
class Animal {
    // Method to be overridden
    void Sound() {
        System.out.println("Animal makes some sound.");
    }
}

// Derived Class 1 (Child Class)
class Dog extends Animal {
    @Override
    void Sound() {
        System.out.println("Dog barks.");
    }
}

// Derived Class 2 (Child Class)
class Cat extends Animal {
    @Override
    void Sound() {
        System.out.println("Cat meows.");
    }
}

public class PolymorphismDemo {
    public static void main(String args[]) {
        // Animal object
        Animal a = new Animal();
        a.Sound(); // Calls Animal sound()

        // Dog object
        Animal d = new Dog(); // Reference of Parent, Object of Child (Polymorphism)
        d.Sound(); // Runtime polymorphism - calls Dog sound()

        // Cat object
        Animal c = new Cat(); // Reference of Parent, Object of Child (Polymorphism)
        c.Sound(); // Runtime polymorphism - calls Cat sound()
    }
}