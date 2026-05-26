package payment;

public class EWalletPayment
        extends PaymentMethod
        implements PaymentProcess {

    public EWalletPayment(double total) {

        super(total);
    }

    @Override
    public void pay() {

        System.out.println(
                "E-Wallet berhasil"
        );
    }

    @Override
    public String getPaymentDetail() {

        return "E-Wallet : Rp " + total;
    }
}