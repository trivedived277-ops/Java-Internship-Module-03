// Parent class
class Payment {

    void pay(int amount) {
        System.out.println("Paid Rs. " + amount);
    }
}

// Existing payment methods (stand-ins, in case yours differ)
class CardPayment extends Payment {

    @Override
    void pay(int amount) {
        System.out.println("Paid Rs. " + amount + " using Card");
    }
}

class UpiPayment extends Payment {

    @Override
    void pay(int amount) {
        System.out.println("Paid Rs. " + amount + " using UPI");
    }
}

// New payment method: CashPayment
class CashPayment extends Payment {

    @Override
    void pay(int amount) {
        System.out.println("Paid Rs. " + amount + " using Cash");
    }
}

public class PaymentDemo {

    public static void main(String[] args) {

        // Payment reference, child objects
        Payment p1 = new CardPayment();
        Payment p2 = new UpiPayment();
        Payment p3 = new CashPayment();   // the new one

        p1.pay(1500);
        p2.pay(800);
        p3.pay(500);
    }
}