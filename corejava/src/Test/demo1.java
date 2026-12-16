package Test;


import java.util.Arrays;
import java.util.Scanner;

public class demo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number :-");
        int n = sc.nextInt();
        for(int row =1; row<=n; row++){
            for(int col =1; col<=row; col++){
                System.out.print(col +"");
            }
            System.out.println(); // next line vr print karto

        }
        sc.close();
    }

}
