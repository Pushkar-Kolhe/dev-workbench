package random.demo;

public abstract class  execute {
    //How to execute constructor of an abstract class?


    void print (){
        System.out.println("Dj");
    }
    abstract void home();

}
class SubClass extends execute{

    @Override
    void print() {
        super.print();
        System.out.println("Print the Statement");
    }

    @Override
    void home() {
        System.out.println("Welcome Home");

    }

    public static void main(String[] args) {
        execute object1 = new SubClass();
        object1.print();
    }
}
