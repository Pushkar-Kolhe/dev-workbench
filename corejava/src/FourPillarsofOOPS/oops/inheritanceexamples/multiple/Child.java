package FourPillarsofOOPS.oops.inheritanceexamples.multiple;

class Child implements Father, Mother {

    public void fatherMethod() {
        System.out.println("I am Father");
    }

    public void motherMethod() {
        System.out.println("I am Mother");
    }

    public static void main(String[] args) {

        Child obj = new Child();  // ONLY CHILD AND REFERENCE OBJECT NI CALL KARTA YETE

        obj.fatherMethod();
        obj.motherMethod();
    }
}