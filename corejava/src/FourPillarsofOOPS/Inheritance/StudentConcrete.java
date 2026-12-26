package FourPillarsofOOPS.Inheritance;

public class StudentConcrete {
    //A class whose object we can create directly
    // is generally called a concrete class.

    void study() {
        System.out.println("I am Studying");
    }


    public static void main(String[] args) {
        StudentConcrete object = new StudentConcrete();
        object.study();
    }
}













