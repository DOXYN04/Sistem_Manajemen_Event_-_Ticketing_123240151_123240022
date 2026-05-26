package payment;

public class TransferPayment
        extends PaymentMethod
        implements PaymentProcess {

    public TransferPayment(double total) {

        super(total);
    }

    @Override
    public void pay() {

        System.out.println(
                "Transfer berhasil"
        );
    }

    @Override
    public String getPaymentDetail() {

        return "Transfer : Rp " + total;
    }
}