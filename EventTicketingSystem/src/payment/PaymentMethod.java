package payment;

public abstract class PaymentMethod {

    protected double total;

    public PaymentMethod(double total) {

        this.total = total;
    }

    // ABSTRACT METHOD
    public abstract String getPaymentDetail();
}