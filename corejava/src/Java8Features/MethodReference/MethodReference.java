package Java8Features.MethodReference;

public class MethodReference {
    public static void main(String[] args) {
        //Runnable is an interface
        //in that run is a method
        Runnable f1 = demo3::Apple;
        Runnable f2 = demo3::Pineapple;
        f1.run();
        f2.run();
    }
}
