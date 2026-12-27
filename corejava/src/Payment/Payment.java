package Payment;

public abstract class Payment {

    double amount;

    public void generatereceipt() {
        System.out.println("Payment is Generating Receipt");
    }

    public abstract void processpayment();

    public abstract void paymentvalidate();
}

class CreditCard extends Payment {
    @Override
    public void processpayment() {
        System.out.println("Credit Card Payment is Valid");
    }

    @Override
    public void paymentvalidate() {
        System.out.println("Payment is Validate");
    }
}

class DebitCard extends Payment {
    @Override
    public void processpayment() {
        System.out.println("Payment Process of DebitCard");

    }

    @Override
    public void paymentvalidate() {
        System.out.println("Payment is Validate");

    }
}
