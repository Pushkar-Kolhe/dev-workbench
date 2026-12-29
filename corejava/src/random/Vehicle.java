package random;

public interface Vehicle {
    abstract void start();
    abstract void stop();
}
abstract class Car implements Vehicle {
    //not mandatory to override the abstarct methods
}
