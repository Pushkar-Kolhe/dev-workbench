package Java8Features.FuntionalInterface;

@FunctionalInterface
interface demo1 {
    void Cake(String name);
}

class Subclass {
    public static void main(String[] args) {
        // Create an instance using a lambda expression
        demo1 Cake = name -> System.out.println("Celebration" + name);
        //Call using the instance reference
        Cake.Cake("Pushkar");
    }
}
    /*
    demo1.Cake("Pushkar");
COMPILER ERROR: Non-static method cannot be
referenced from a static context
*/


