package c04_oops.inheritance;

public class Anonymous {
    public static void main(String[] args) {
        abstract class A {
            abstract void method1();
        }
        A ref = new A(){
            @Override
            void method1() {
                System.out.println("This is the method 1");
            }
        };
            ref.method1();

    }
}

    /*class Child extends GrandParent{
        void show(){
            System.out.println("This is the method 2");
        }*/




