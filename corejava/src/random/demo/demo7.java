package random.demo;
//reverse :- 4793
public class demo7 {
    public static void main(String[] args) {
        int number=4793;
        int reverse = 0;
        while (number>0){
            int lasdigit = number%10;
            reverse = (reverse*10) +lasdigit;//3 , 39..
            number/=10;
            System.out.println(reverse);


        }

}}
