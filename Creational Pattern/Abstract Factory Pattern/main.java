// interfaces 
interface PaymentGateway{
    void processPayment(double amount);
}
interface Invoice{
    void genarateInvoice();
}
// process payment and invoice for india 
class RazorPay implements PaymentGateway{
    @Override
    public void processPayment(double amount){
        System.out.println("Payment Processing by RazorPay" + amount);
    }
}
class payU implements  PaymentGateway{
    @Override
    public void processPayment(double amount){
        System.out.println("Payment Processing by payU" + amount);
    }
}
class GstInvoice implements Invoice{
    public void genarateInvoice(){
        System.out.println("Generating GST Invoice for India.");
    }
}
// process payment and invoice for USA
class Paypal implements PaymentGateway{
    @Override
    public void processPayment(double amount){
        System.out.println("Payment Processing by PayPal" + amount);
    }
}
class StripeGateway implements  PaymentGateway{
    @Override
    public void processPayment(double amount){
        System.out.println("Payment Processing by StripeGateway" + amount);
    }
}
class USAInvoice implements Invoice{
    @Override
    public void genarateInvoice(){
        System.out.println("Generating GST Invoice for USA.");
    }
}
//Abstract Factory
interface Factory{
    PaymentGateway CreatePaymentGatway(String GetWayType);
    Invoice CreateInvoice();
} 
class IndiaFactory implements Factory{
    @Override
    public PaymentGateway CreatePaymentGatway(String GetWayType){
        if(GetWayType.equalsIgnoreCase("razorpay")){
            return new RazorPay();
        } else if(GetWayType.equalsIgnoreCase("payu")){
            return new payU();
        }
        throw new IllegalArgumentException("Unknown India payment gateway: " + GetWayType);
    }

    @Override
    public Invoice CreateInvoice(){
        return new GstInvoice();
    }
}

class UsaFactory implements Factory{
    @Override
    public PaymentGateway CreatePaymentGatway(String GetWayType){
        if(GetWayType.equalsIgnoreCase("paypal")){
            return new Paypal();
        } else if(GetWayType.equalsIgnoreCase("stripe")){
            return new StripeGateway();
        }
        throw new IllegalArgumentException("Unknown USA payment gateway: " + GetWayType);
    }

    @Override
    public Invoice CreateInvoice(){
        return new USAInvoice();
    }
}

class CheckOutFactory{
    private PaymentGateway pg;
    private Invoice invoice;

    CheckOutFactory(Factory factory, String gatewayType){
        this.pg = factory.CreatePaymentGatway(gatewayType);
        this.invoice = factory.CreateInvoice();
    }

    void completeOrder(double amount){
        pg.processPayment(amount);
        invoice.genarateInvoice();
    }
}

class Main{
    public static void main(String[] args){
        CheckOutFactory indiaOrder = new CheckOutFactory(new IndiaFactory(), "razorpay");
        indiaOrder.completeOrder(1500.50);

        CheckOutFactory usaOrder = new CheckOutFactory(new UsaFactory(), "stripe");
        usaOrder.completeOrder(2500.75);
    }
}

