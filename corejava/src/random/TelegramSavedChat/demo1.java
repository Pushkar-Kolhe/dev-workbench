package random.TelegramSavedChat;
import java.util.Scanner;

public class demo1 {
    //Write a program using switch case statement
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first Number:-");
        double num1 = scanner.nextDouble();
        System.out.println("Enter the Second Number:-");
        double num2 = scanner.nextDouble();

        System.out.println("Choose an operator(+,-,*,%,/))");
        char operator = scanner.next().charAt(0);
      double result;

        switch (operator){
            case '+':
                result = num1 + num2;
                System.out.println("Result"+ num1 + num2);
            case '-':
                result = num1 - num2;
                System.out.println("Result"+num1+-num2);
            case '*':
                result = num1*num2;
                System.out.println("Result"+num1*num2);
            case '%':
                result=num1 % num2;
                System.out.println("Result" + num1 % num2);
                break;
            default:
                System.out.println("Invalid input or output");
                break;
        }
        scanner.close();
    }
}
