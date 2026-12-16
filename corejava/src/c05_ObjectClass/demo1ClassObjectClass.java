package c05_ObjectClass;

public class demo1ClassObjectClass {
    public static void main(String[] args) {
        class Student {
            int id;
            String name;

            public Student(int id, String name) {
                this.id = id;
                this.name = name;
            }}
            Student reference = new Student(21,"Pushkar");
            Class result = reference.getClass();
            System.out.println(result);
            System.out.println(result.getName());



    }
}


