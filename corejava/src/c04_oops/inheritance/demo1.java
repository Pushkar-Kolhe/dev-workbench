package c04_oops.inheritance;

public class demo1 {
    public static void main(String[] args) {

        class Parent{
              void method1(){
                System.out.println("GrandParent class method1");
            }
        }
        class Child extends Parent{
            void method2(){
                System.out.println("Child class method2");
            }
        }
        Parent parent = new Parent();

        parent.method1();



    }
}
