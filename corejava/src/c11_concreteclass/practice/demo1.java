package c11_concreteclass.practice;

public abstract class demo1 {

    // Abstract class
    void stop() {
        System.out.println("Car Stopped");
    }
}

// Concrete class
class car extends demo1 {

    void start() {
        System.out.println("Car Started");
    }
}

class Main {

    public static void main(String[] args) {

        // demo1 d = new demo1(); // Compilation error

        car c = new car();

        c.start();
        c.stop();

        // Parent reference, child object
        demo1 d = new car();

        d.stop();
    }
}