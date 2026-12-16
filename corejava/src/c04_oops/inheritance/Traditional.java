package c04_oops.inheritance;

public class Traditional {
    public static void main(String[] args) {
        class Parent{
            void method1(){
                System.out.println("Hii i am parent");
            }
        }class Child extends Parent{
            void method2(){
                System.out.println("Hii i am Child");
            }}
            Parent ref1 = new Parent();
            ref1.method1();


    }
}
