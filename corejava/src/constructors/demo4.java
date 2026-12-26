package constructors;

public class demo4 {

    // CONSTRUCTOR CHAINING

    demo4() {
        System.out.println("GrandParent class");
    }

    void display() {
        System.out.println("I am method of parent ");
    }

    class CHILD extends demo4 {
        CHILD() {
            super();// java automatically calls
            System.out.println("I am work");

        }

        public static void main(String[] args) {
            demo4 object1 = new demo4();//outer class obj
            demo4.CHILD object2= object1.new CHILD();//creating inner class obj
            object1.display();//calling inner class

        }
    }
}