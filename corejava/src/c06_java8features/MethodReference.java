package c06_java8features;

public class MethodReference {
    @FunctionalInterface
    interface NotificationService{
        void notify (String message);
    }
    public static void main(String[] args) {


        //Reference by static
        NotificationService ref1 = MethodReference::method1;
        ref1.notify("Hello");
    }
    // Creating Method to Static Method
    public static void method1 (String message){
        System.out.println("static :"+ message);
    }
    // Creating Method to Non Static Method
    public void method2(String message){
        System.out.println("non-static :"+message);
    }
    // Creating Method to Constructor
    MethodReference(String message){
        System.out.println("constructor"+ message);
    }
}
