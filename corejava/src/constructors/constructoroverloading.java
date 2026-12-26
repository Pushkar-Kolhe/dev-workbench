package constructors;

public class constructoroverloading {
    //CONSTRUCTOROVERLOADING
    // Concept: Having multiple constructors in the same class with different parameter lists.
    //Real-world example: Sometimes you want to create a compactimmutable using only a name.
    // Sometimes you want to provide both name and age.

    String name ;
    int age ;
    constructoroverloading(String name){
        this.name = name;
    }
     constructoroverloading(int age){
        this.age=age;
    }

    public static void main(String[] args) {
        constructoroverloading s1 = new constructoroverloading("pushakr");

        constructoroverloading s2 = new constructoroverloading(90);

        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s2.age);

    }
}
