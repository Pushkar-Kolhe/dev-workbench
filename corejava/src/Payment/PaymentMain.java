package Payment;

public class PaymentMain {
public static void processpayment(Payment payment) {
        payment.processpayment();
    }

    public static void main(String[] args) {
        Payment CreditCard = new CreditCard();
        Payment DebitCard = new DebitCard();
        CreditCard.paymentvalidate();
        DebitCard.paymentvalidate();
        CreditCard.processpayment();
        DebitCard.processpayment();

    }
}
