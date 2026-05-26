package controller;

import dao.PaymentDAO;
import javax.swing.JComboBox;

public class PaymentController {

    PaymentDAO dao = new PaymentDAO();

    public void loadBooking(JComboBox combo) {

        dao.loadBooking(combo);
    }

    public void payment(
            int idBooking,
            String metode) {

        dao.savePayment(
                idBooking,
                metode,
                "LUNAS"
        );
    }
}