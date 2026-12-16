package random.demo;

public class maxofthreenumbers {
    public static void main(String[] args) {
        int number1 = 33;
        int number2 = 30;
        int number3 = 93;
        System.out.println(
                number1>number2&&number2>number3
                        ?"max"+number1
                        :number2>number1&&number2>number3
                        ?"max"+number2
                        :"max"+number3);


    }}
