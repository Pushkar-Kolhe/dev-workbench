package c11_concreteclass.practice;

public interface demo3 {

    void A();
}
class child implements demo3{
    @Override
    public void A() {
        System.out.println("I am interface");

    }
    void B(){
        System.out.println("Concrete");
    }

    public static void main(String[] args) {
        demo3 obj1 = new child();
        obj1.A();
        child obj2 = new child();
        obj2.B();

    }
}
