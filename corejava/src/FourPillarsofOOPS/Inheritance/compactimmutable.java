package FourPillarsofOOPS.Inheritance;


    // TO COMPACT VERSION OF IMMUTABLE CLASS IS DONE BY USING RECORD

    public record compactimmutable(String name, int age) {
        public static void main(String[] args) {
            compactimmutable object = new compactimmutable("Pushakr",21);
            System.out.println(object.name());
            System.out.println(object.age());
            //object.age=31;
        }
    }
