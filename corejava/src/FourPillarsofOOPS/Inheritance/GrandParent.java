package FourPillarsofOOPS.Inheritance;

public interface GrandParent {
    //Multiple inheritance
    //Here in parent we can write default , private ,static with body)
    void House();
}
 interface Mother {
    void Car();
}
 class Parent implements GrandParent , Mother {
    @Override
    public void House(){
        System.out.println("GrandParent House");
    }
    public void Car(){
        System.out.println("Mother Car");
    }

     public static void main(String[] args) {
        Parent object = new Parent();
        object.House();
        object.Car();

     }
}
