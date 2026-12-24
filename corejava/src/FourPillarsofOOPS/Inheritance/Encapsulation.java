package FourPillarsofOOPS.Inheritance;

public class Encapsulation {
    //FOUR PILLAR OF OOPS ARE
    // 1)Encapsulation=Data Hiding
    // 2)Abstraction=Hiding Complexity
    // 3)Ploymorphism = multiple beahviours
    // 4)Inhertinace = code reusability

    static class Student {
        private int age;
        private String name;

        public void setAge(int age) {
            if (age > 0) {
                this.age = age;
            }
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public String getName() {
            return name;
        }
    }

    public static void main(String[] args) {
//        Encapsulation object = new Encapsulation();
        Student object1 = new Student(); //when student is static

        object1.setAge(-6);

        object1.setName("Pushakr");
//           Encapsulation.Student object2  =
//                   new Encapsulation.Student();
//           obj

        System.out.println(object1.getAge());
        System.out.println(object1.getAge());
        System.out.println(object1.getAge());
        System.out.println(object1.getName());
    }

}
