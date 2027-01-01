package Java8Features.FuntionalInterface;

public class MethodReference {
    public static void main(String[] args) {
        Runnable f1 = demo3::Apple;
        Runnable f2 = demo3::Pineapple;
        f1.run();
        f2.run();
    }
}
