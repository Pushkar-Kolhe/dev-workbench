package FourPillarsofOOPS.Inheritance;

public final class immutable {

    // we use only getter methods no setter methods

    private final String name;
    private final int age;

    immutable(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
 class  Test{
    public static void main(String[] args) {
        immutable object = new immutable("Pushakr", 21);
        //System.out.println(object.age); not recommended use getter
        System.out.println(object.getName());
    }
}



