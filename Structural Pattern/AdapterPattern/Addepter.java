interface PaymentGateWay{
    void pay(String orderId,double amount);
}

class payU implements PaymentGateWay{
    @Override
    public void pay(String orderId,double amount){
        System.out.println("Paid Rs." + amount + " using PayU for order: " + orderId);
    }

}
class RazorpayApi{
    public void makePayment(String invoiceId,double amountInRupees){
        System.out.println("Paid Rs." + amountInRupees + " using Razorpay for invoice: " + invoiceId);
    }
}
class RazorpayAdapter implements PaymentGateWay{
    private RazorpayApi rp;
    public RazorpayAdapter(){
        this.rp = new RazorpayApi();
    }
    public void pay(String orderId,double amount){
        rp.makePayment(orderId, amount);
    }
}

class CheckoutService{
    private PaymentGateWay pg;

    public CheckoutService(PaymentGateWay p){
        this.pg = p;
    }
    public void checkout(String orderId,double amount){
        pg.pay(orderId, amount);
    }
}
public class Addepter {
    public static void main(String[] args) {
        CheckoutService checkoutService = 
            new CheckoutService(new RazorpayAdapter());
            
        checkoutService.checkout("12", 1780);
    }
}
