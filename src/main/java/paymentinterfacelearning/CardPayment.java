package paymentinterfacelearning;

public class CardPayment implements PaymentMethod{
    public void pay(double amt){
        System.out.println("paid via card");
    }


}
