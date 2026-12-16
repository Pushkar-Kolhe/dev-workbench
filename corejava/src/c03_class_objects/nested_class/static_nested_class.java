package c03_class_objects.nested_class;

public class static_nested_class {
    static class OuterClass{
        static class InnerClass{
            void method(){
                int age = 20;
                System.out.println(age);
            }

        }
    }


    public static void main(String[] args) {
        //Outer outer = new Outer();  does not access to outer instance class
        OuterClass.InnerClass object = new OuterClass.InnerClass();
        object.method();

    }
}
