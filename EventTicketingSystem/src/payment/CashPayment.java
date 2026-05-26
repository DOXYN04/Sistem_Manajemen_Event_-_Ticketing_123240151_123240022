package payment;

public class CashPayment
        extends PaymentMethod
        implements PaymentProcess {

    public CashPayment(double total) {

        super(total);
    }

    @Override
    public void pay() {

        System.out.println(
                "Pembayaran cash berhasil"
        );
    }

    @Override
    public String getPaymentDetail() {

        return "Cash : Rp " + total;
    }
}