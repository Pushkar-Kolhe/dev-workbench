package c11_concreteclass.practice;

public abstract class demo2 {
    //abstract class
    abstract void A();
}
class B extends demo2 {

    @Override
    void A() {
        System.out.println("Abstract method implemented");
    }

    void B() {
        System.out.println("I am concrete");//concrete class
    }


    public static void main(String[] args) {
        //calling abstarct
        demo2 obj = new B();
        obj.A();
        //calling concrete
        B obj1 = new B();
        obj1.B();


    }
}



