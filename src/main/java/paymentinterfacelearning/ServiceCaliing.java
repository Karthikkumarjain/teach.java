package paymentinterfacelearning;

public class ServiceCaliing {
    PaymentMethod method;
    double amount;

    public ServiceCaliing(PaymentMethod method, double amount){
        this.method=method;
        this.amount=amount;

    }
    public ServiceCaliing(){}

    public void checkout(){
        this.method.pay(230);


    }


}
