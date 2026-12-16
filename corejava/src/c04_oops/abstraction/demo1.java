package c04_oops.abstraction;



        //constructor of an abstract class
        abstract class Payment{
            void pay(){
                System.out.println("Processing the payment");
            }}
            class UPI extends Payment {
                // payment la inherit kel ithe
            }
            public class demo1 {
                public static void main(String[] args) {
                    UPI obj = new UPI();
                    obj.pay();

            }}

