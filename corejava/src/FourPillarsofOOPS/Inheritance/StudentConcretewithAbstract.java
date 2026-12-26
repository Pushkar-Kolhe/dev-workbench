package FourPillarsofOOPS.Inheritance;

public abstract class StudentConcretewithAbstract {
    void study(){} //concrete method
   abstract void Work(); //abstract method
}
 class Bacha extends StudentConcretewithAbstract{
    @Override
            void study(){
        System.out.println("Showing Error");
    }

     @Override
     void Work() {
         System.out.println("Working");
     }

     public static void main(String[] args) {
         Bacha object = new Bacha();
         object.study();
         object.Work();
     }
}
