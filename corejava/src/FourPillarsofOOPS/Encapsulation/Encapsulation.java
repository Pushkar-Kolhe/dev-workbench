package FourPillarsofOOPS.Encapsulation;
//outer class
public class Encapsulation {
    //FOUR PILLAR OF OOPS ARE
    // 1)Encapsulation=Data Hiding (getter + setter)
    // 2)Remote=Hiding Complexity
    // 3)Ploymorphism = multiple beahviours
    // 4)Inhertinace = code reusability

    static class Student {
        //Inner class
        private int age;
        private String name;

        public void setAge(int age) {
            //methods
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
//           Encapsulation.compactimmutable object2  =
//                   new Encapsulation.compactimmutable();
//           obj

        System.out.println(object1.getAge());
        System.out.println(object1.getAge());
        System.out.println(object1.getAge());
        System.out.println(object1.getName());
    }

}
