package constructors;

public class demo3 {
    //COPY CONSTRUCTOR
    String name ;
    int age ;


    demo3(String name , int age){
        this.name = name;
        this.age = age;
    }
    //copy constructor actual
    demo3(demo3 ref){
        this.name = ref.name;
        this.age = ref.age;
    }

    public static void main(String[] args) {
        demo3 s1 = new demo3("Pokemon",31);
        demo3 s2 = new demo3(s1);//copy ahe
        s2.age=0;
        System.out.println(s2.age);
    }

}
