package Java8Features.FuntionalInterface;

public class EcommerceApp {

     static void main(String[] args) {

        Order payment = () -> System.out.println("Payment Processed successfully");
        Order notification = () -> System.out.println("Order confirm notification");
        Order inventory = () -> System.out.println("Inventory Updated");
        payment.execute();
        notification.execute();
        inventory.execute();
    }


}

