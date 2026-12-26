package c04_oops;

public class Demo3 {
    public static void main(String[] args) {
        class Parent1{
            int commonVariable = 100;
            void m1(){
                System.out.println("GrandParent m1");
            }
            void commonMethod(){
                System.out.println("commonMethod of parent");
            }
        }
        class Child1 extends Parent1{
            int commonVariable = 200;
            void m2(){
                System.out.println("Child m2");
            }
            void commonMethod(){
                System.out.println("commonMethod of work");
            }
        }

        // case.03
//        Parent1 pc = new Child1();
//        pc.m1();
////        pc.m2(); //CTE
//        System.out.println(pc.commonVariable); //parent
//    pc.commonMethod();

        Child1 child1 = new Child1();
        child1.m1();
        System.out.println(child1.commonVariable);
        child1.m2();
        child1.commonMethod();
    }


}

