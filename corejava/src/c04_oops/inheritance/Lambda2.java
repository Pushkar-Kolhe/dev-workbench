package c04_oops.inheritance;

public class Lambda2 {
    @FunctionalInterface
    interface MainInterface {
        void show();
    }

    public static void main(String[] args) {
        MainInterface reference = () -> System.out.println("Lambda Expression");
        reference.show();
    }
}



