package c10_exception_handling;

public class demo1 {
    public static void main(String[] args) {
        String str = null;
        System.out.println(str.length());//NullPointerException
        System.out.println(new int[]{}[0]);//ArrayIndexOutOfBoundsException
        System.out.println(10/0);//ArithmeticException
    }
}
