package c04_oops;

public class Demo2 {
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
        Parent1 pc = new Child1();
        pc.m1();
//        pc.m2(); //CTE
        System.out.println(pc.commonVariable); //parent
    pc.commonMethod();
    }


    public static class Demo1 {
        public static void main() {
            class Parent{

                void m1(){
                    System.out.println("GrandParent m1");
                }
                void m2(){
                    System.out.println(" GrandParent class method m2");

                }

            }

            class Child extends Parent{

                void m2(){
                    System.out.println("Child class method m2");
                }

                void m3(){
                    System.out.println("Child m3");
                }
            }



            Child child = new Child(); // case.02
            child.m1();//parent
            child.m2();//overriden method
            child.m3();//work
        }
    }

    public static class demo1 {
        public static void main(String[]args){
            class Parent{

            void m1(){
                System.out.println("GrandParent m1");
            }
            void m2(){
            System.out.println("Both GrandParent and Child m2");

            }

        }

        class Child extends Parent{

            void m2(){
            System.out.println("Both GrandParent and Child m2");
            }

            void m3(){
                System.out.println("Child m3");
            }
        }



            Child child = new Child(); // case.02
            child.m1();//parent
            child.m2();//overriden method
            child.m3();//work
        }
    }
}

