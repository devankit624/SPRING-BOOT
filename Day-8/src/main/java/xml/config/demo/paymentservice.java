package xml.config.demo;

public class paymentservice {

    private String type;
    private int count;

    public paymentservice(String type , int count) {
        this.type = type;
        this.count = count;
    }

    public void pay() {
        System.out.println("Payment Done");
        System.out.println("Type of Payment is " + type);
    }
}
