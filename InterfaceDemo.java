// Main class - put this FIRST
public class InterfaceDemo {
    public static void main(String[] args) {
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        v1.start();
        v1.stop();

        v2.start();
        v2.stop();
    }
}

// Interface
interface Vehicle {
    void start();
    void stop();
}

// Class implementing the interface
class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("Car starts with a key.");
    }

    @Override
    public void stop() {
        System.out.println("Car stops with a brake pedal.");
    }
}

// Another class implementing the same interface
class Bike implements Vehicle {
    @Override
    public void start() {
        System.out.println("Bike starts with a kick.");
    }

    @Override
    public void stop() {
        System.out.println("Bike stops with a hand brake.");
    }
}