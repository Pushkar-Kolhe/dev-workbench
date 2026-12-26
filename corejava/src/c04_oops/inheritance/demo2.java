package c04_oops.inheritance;

public class demo2 {
    public static void main(String[] args) {
        class Parent {
             void ExistingMethod() {
                System.out.println("This is the method 1");
            }
         class Child extends Parent {
                @Override
                 void ExistingMethod() {
                    System.out.println("This is the method 2");
                    super.ExistingMethod();
                }
                /*GrandParent work = new GrandParent();
                work.ExistingMethod();*/


         }
        }
    }
}
