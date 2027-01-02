package FourPillarsofOOPS.Polymorphism;

public class Polymorphism {
    Polymorphism(int a ,int b){
        System.out.print("Addition :-" );
        System.out.println(a+ b);
    }
    Polymorphism(int a , int b , int c){
        System.out.println("Substraction :-" + (a  -b +c));
    }

    public static void main(String[] args) {
        Polymorphism obj = new Polymorphism(2,7);
        Polymorphism obj1 = new Polymorphism(2,7,9);


    }
}
