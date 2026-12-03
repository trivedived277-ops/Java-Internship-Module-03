
abstract class Payment {

    // Abstract method
    abstract void pay(double amount);

    // Normal method
    void paymentSuccess() {
        System.out.println("Payment successful!");
    }
}

class UpiPayment extends Payment {

    @Override
    void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using UPI");
    }
}

class CardPayment extends Payment {

    @Override
    void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using Card");
    }
}

public class AbstractionDemo {

    public static void main(String[] args) {

        Payment p1 = new UpiPayment();
        Payment p2 = new CardPayment();

        p1.pay(1000);
        p1.paymentSuccess();

        p2.pay(2000);
        p2.paymentSuccess();
    }
}
