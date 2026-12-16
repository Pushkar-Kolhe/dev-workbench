package c02_control_statements;

public class EvenOdd {
    public static void main(String[] args) {
        int number = 10;
        for(int i = 1; i<=number ;i++){
            if(i%2==0){
                System.out.println(i + " is an even number");
            }else{
                System.out.println(i + " is an odd number");
            }
        }
        
    }
        
}
