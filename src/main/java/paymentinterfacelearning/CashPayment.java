package paymentinterfacelearning;

public class CashPayment implements PaymentMethod {

    public void pay(double amt) {
        //Paid Rs." + amount + " in Cash

        System.out.println("Paid Rs." + amt + "in Cash");

    }
}
