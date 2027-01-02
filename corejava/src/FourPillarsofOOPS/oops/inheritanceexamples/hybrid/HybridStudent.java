package FourPillarsofOOPS.oops.inheritanceexamples.hybrid;

public class HybridStudent {    // (GrandParent class)

    //COMBINATION OF MULTIPLE AND ANY OTHER WE USEING HIERARCHICAL

    HybridStudent() {
        System.out.println("Constructor");
    }


    public static void main(String[] args) {
        work object2 = new Mangu();
        object2.Homework();
        object2.LearningTables();
    }
}

    class Changu extends HybridStudent {    // (Child class)  //run only this to get o/p "Constructor"
        public static void main(String[] args) {
            Changu object1 = new Changu();
        }


    }class Mangu implements work {  // (Interface implementation)
        @Override
        public void Homework() {System.out.println("I am interface 1st method");
        }

        @Override
        public void LearningTables() {
            System.out.println("I am interface 2nd method");
        }
    }






