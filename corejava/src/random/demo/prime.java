package random.demo;

public class prime {
    public static void main(String[] args) {
        int n = 9;
        boolean isPrime = true;

        if(n<=0){
            isPrime = false;}
        else{
            for (int i =2 ; i<n ;i++) {
                if (n % i == 0) {
                    isPrime = false;
                }
            }}
        System.out.println(isPrime);}}