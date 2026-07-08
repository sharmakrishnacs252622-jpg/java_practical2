// Main class - MUST BE FIRST when running on most online compilers
public class AbstractDemo {
    public static void main(String[] args) {
        Animal a1 = new Dog();
        Animal a2 = new Cat();

        a1.sound();
        a1.eat();

        a2.sound();
        a2.eat();
    }
}

// Abstract class
abstract class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    abstract void sound();

    void eat() {
        System.out.println(name + " is eating.");
    }
}

// Subclass 1
class Dog extends Animal {
    Dog() {
        super("Dog");
    }

    @Override
    void sound() {
        System.out.println("Dog says: Woof Woof");
    }
}

// Subclass 2
class Cat extends Animal {
    Cat() {
        super("Cat");
    }

    @Override
    void sound() {
        System.out.println("Cat says: Meow Meow");
    }
}