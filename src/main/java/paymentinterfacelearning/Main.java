package paymentinterfacelearning;

public class Main {

    public static void main(String[] args) {
        ServiceCaliing serviceCaliing = new ServiceCaliing(new CashPayment(),400);
      serviceCaliing.checkout();

    }
}
