package JVM;

public class demo2 {
    //Another Example for JAVA is strictly call by value
    public static void main(String[] args) {
        int balance = 1000;
        withdraw(balance);
        System.out.println("Main balance :-  " + balance);
    }
        public static void withdraw (int amount) {
           amount=10;
            System.out.println("Withdraw amount :-  " + amount);

        }
    }
