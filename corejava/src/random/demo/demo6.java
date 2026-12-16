package random.demo;
//check is it palindrome
public class demo6 {
    public static void main(String[] args) {
        int number = 181;
        int original=number;
        int reverse = 0 ;
        while(number>0){
            reverse=reverse*10+number%10;
            number/=10;


        }System.out.println( original==reverse?"its palindrome":"its not palindrome");
    }
}
