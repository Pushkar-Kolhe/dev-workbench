package JVM;

public class demo1 {
    public static void main(String[] args) {
        //Example for JAVA is strictly call by value

        int number1 = 11;

        int number2 = 22;

        display(number1, number2);

        System.out.println("number1 = " + number1);

        System.out.println("number2 = " + number2);

    }


    public static void display(int number1, int number2) {

        number1 = 100;

        number2 = 200;

        System.out.println("number1 = " + number1);

        System.out.println("number2 = " + number2);

    }
}
