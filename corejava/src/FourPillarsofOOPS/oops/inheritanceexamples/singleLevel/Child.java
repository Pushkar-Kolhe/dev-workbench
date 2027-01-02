package FourPillarsofOOPS.oops.inheritanceexamples.singleLevel;

public class Child extends Parent{
    void show (){
        System.out.println("I am Child");
    }

    public static void main(String[] args) {

        Child object = new Child();
        object.show();
        Parent object1 = new Parent();
        object1.Parent();

    }


}
