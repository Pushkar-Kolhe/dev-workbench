package Leetcode;

public class palindrome {
    public static void main(String[] args) {
        int n = 129;

        if (n < 0) {
            System.out.println(false);
            return;
        }
        int reversenum = 0;
        int original = n;
        while (n > 0) {
            int numb = n % 10; // gives last number
            reversenum = reversenum * 10 + numb;
             n = n / 10; //remaining no.



        }
        System.out.println((reversenum == original));  {

        }


    }


}
