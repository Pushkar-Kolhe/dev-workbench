package constructors;

public class demo2 {
    //PARAMETERIZED CONSTRUCTOR
     String name ;
    int AGE ;
    public demo2 ( String name,int AGE) {
       this. name =name;
        this.AGE = AGE;
    }

    public static void main(String[] args) {

        demo2 s1 = new demo2("Pushakr",21);
        System.out.println(s1.name );
        System.out.println(s1.AGE);
    }


}
