package c04_oops;

public class demo4_immutable_class {

    public static void main(String[] args) {

        Student s = new Student(21, 21, "Pushkar");

        System.out.println(s.getAge());
        System.out.println(s.getRoll());
        System.out.println(s.getName());
    }
}

final class Student {

    private final int age;
    private final int roll;
    private final String name;

    public Student(int age, int roll, String name) {
        this.age = age;
        this.roll = roll;
        this.name = name;
    }

    // No setter methods

    public int getAge() {
        return age;
    }

    public int getRoll() {
        return roll;
    }

    public String getName() {
        return name;
    }
}