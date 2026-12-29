package Java8Features.FuntionalInterface;

interface demo1 {
     void Cake (String name);
}
class Subclass {
    public static void main(String[] args) {
    demo1 Cake = name -> System.out.println("Celebration" + name);
    Cake.Cake("Pushkar");
    }
    }


