package xml.config.demo;

public class orderservice {

    paymentservice payment;

    public orderservice(paymentservice payment) {
        this.payment = payment;
        System.out.println("Order Service Created");
    }

    public void placeorder() {
        payment.pay();
        System.out.println("Order Placed");
    }
}
