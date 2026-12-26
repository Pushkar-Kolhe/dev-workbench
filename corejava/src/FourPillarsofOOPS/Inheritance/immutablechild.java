package FourPillarsofOOPS.Inheritance;

public class immutablechild {
    public static void main(String[] args) {
        immutable object = new immutable("Pushakr",21);
        //System.out.println(object.name); why error becoz we cannot access private variable
        System.out.println(object.getName());

    }
}
